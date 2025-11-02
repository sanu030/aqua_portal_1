package com.abm.mainet.common.util;

import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.exception.FrameworkException;

/**
 * @author Ritesh.Patil Used for text encryption decryption
 *
 */
@Primary
public class EncryptionAndDecryption {

    static Logger logger = org.slf4j.LoggerFactory.getLogger(EncryptionAndDecryption.class);

    public static void main(final String[] args) throws IllegalBlockSizeException {
        final String name = "Ritesh.Patil";
        EncryptionAndDecryption.encrypt(name);
    }

    private static byte[] key = "KNOWLEDGEABMWARE".getBytes();    
    private static byte[]  authKey= "GCMNOPADDING".getBytes();

    public static String encrypt(final String strToEncrypt) throws IllegalBlockSizeException {
        try {
            final Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            final SecretKeySpec secretKey = new SecretKeySpec(key, "AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            final String encryptedString = Base64.encodeBase64URLSafeString(cipher.doFinal(strToEncrypt.getBytes()));
            return encryptedString;
        } catch (final IllegalBlockSizeException e) {
            throw e;
        } catch (final Exception e) {
            throw new FrameworkException(e);
        }

    }

    public static String decrypt(final String strToDecrypt) throws IllegalBlockSizeException {
        try {

            final Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5PADDING");
            final SecretKeySpec secretKey = new SecretKeySpec(key, "AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            final String decryptedString = new String(cipher.doFinal(Base64.decodeBase64(strToDecrypt)));
            return decryptedString;
        } catch (final IllegalBlockSizeException e) {
            throw e;
        } catch (final Exception e) {
            throw new FrameworkException(e);
        }
    }

    
    public static String encryptUsingGCMPadding(String input) throws Exception {
        // byte[] keyBytes = new byte[16]; // 128-bit key
         //SecureRandom random = new SecureRandom();
         //random.nextBytes(keyBytes);
         SecretKey secretKey = new SecretKeySpec(key,"AES");
         Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

         //byte[] iv = new byte[12]; // 96 bits IV
         //random.nextBytes(iv);
         GCMParameterSpec gcmSpec = new GCMParameterSpec(128, authKey); // 128-bit authentication tag length
         cipher.init(Cipher.ENCRYPT_MODE, secretKey, gcmSpec);
         byte[] ciphertext = cipher.doFinal(input.getBytes());
        // byte[] authenticationTag = cipher.getParameters().getParameterSpec(GCMParameterSpec.class).getIV();
         return new String(Base64.encodeBase64(ciphertext));
        

        
     }
     
     public static String decryptUsingGCMPadding(String input) throws Exception {
         SecretKey secretKey = new SecretKeySpec(key, "AES");
         Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
         GCMParameterSpec gcmSpec = new GCMParameterSpec(128, authKey);        
         cipher.init(Cipher.DECRYPT_MODE, secretKey, gcmSpec);
         byte[] output = cipher.doFinal(Base64.decodeBase64(input));        
        return new String(output);
     }
}
