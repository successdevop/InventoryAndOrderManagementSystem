package com.sioms.utility;

import com.sioms.exceptions.AppExceptionHandler;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

import static com.sioms.config.Config.ALGORITHM;

public class AuthUtil{
    public static byte[] generateSalt(){
        byte[] salt = new byte[16];
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.nextBytes(salt);
        return salt;
    }

    public static String hashPassword(String password) throws AppExceptionHandler {
        byte[] salt = generateSalt();
        try{
            MessageDigest digest = MessageDigest.getInstance(ALGORITHM);

            //Apply the salt first
            digest.update(salt);

            //Compute hash from password bytes
            byte[] hashedBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));

            //Convert both salt and hash to Base64 strings
            String saltStr = Base64.getEncoder().encodeToString(salt);
            String hashStr = Base64.getEncoder().encodeToString(hashedBytes);

            //Return them combined together
            return saltStr+":"+hashStr;
        }catch (NoSuchAlgorithmException e) {
            throw new AppExceptionHandler(ALGORITHM+"algorithm not found", e);
        }
    }

    public static boolean verifyPassword(String password, String storedPassword) throws AppExceptionHandler {
        // Split the stored string back into the salt and the original hash
        String[] parts = storedPassword.split(":");

        if(parts.length != 2){
            return false; //Malformed stored password string
        }

        //Decode the original salt from Base64 into bytes
        byte[] salt = Base64.getDecoder().decode(parts[0]);

        //Decode the original stored hash back from Base64 into bytes
        byte[] originalHash = Base64.getDecoder().decode(parts[1]);

        try {
            // Re-hash the login attempt password using the ORIGINAL salt
            MessageDigest digest = MessageDigest.getInstance(ALGORITHM);
            digest.update(salt);
            byte[] newHashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));

            // Use MessageDigest.isEqual for a secure, constant-time byte comparison
            return MessageDigest.isEqual(newHashBytes, originalHash);
        }catch (NoSuchAlgorithmException e) {
            throw new AppExceptionHandler(ALGORITHM+"algorithm not found", e);
        }
    }
}