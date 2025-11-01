package com.art.steamaccountbook.utils;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * AES加密工具类
 *
 * @author Jiahang Li
 * @version 1.0.0
 * @since 2024/7/11 16:58
 */
public class AesEncryptUtils {

    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/ECB/PKCS5Padding";
    private static final String DEFAULT_KEY = "ez4operation2024"; // 16字节密钥

    private AesEncryptUtils() {
    }

    /**
     * 加密
     *
     * @param plain 明文
     * @return 密文
     */
    public static byte[] encrypt(byte[] plain) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(DEFAULT_KEY.getBytes(StandardCharsets.UTF_8), ALGORITHM);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec);
            return cipher.doFinal(plain);
        } catch (Exception e) {
            throw new RuntimeException("加密失败", e);
        }
    }

    /**
     * 加密
     *
     * @param plain 明文
     * @return 密文
     */
    public static byte[] encrypt(String plain) {
        return encrypt(plain.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 加密
     *
     * @param plain 明文
     * @return 密文
     */
    public static String encryptAsString(String plain) {
        return Base64.getEncoder().encodeToString(encrypt(plain));
    }

    /**
     * 加密
     *
     * @param plain 明文
     * @return 密文
     */
    public static String encryptAsString(byte[] plain) {
        return Base64.getEncoder().encodeToString(encrypt(plain));
    }

    /**
     * 解密
     *
     * @param text 密文
     * @return 明文
     */
    public static byte[] decrypt(byte[] text) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(DEFAULT_KEY.getBytes(StandardCharsets.UTF_8), ALGORITHM);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, keySpec);
            return cipher.doFinal(text);
        } catch (Exception e) {
            throw new RuntimeException("解密失败", e);
        }
    }

    /**
     * 解密
     *
     * @param text 密文
     * @return 明文
     */
    public static byte[] decrypt(String text) {
        return decrypt(Base64.getDecoder().decode(text));
    }

    /**
     * 解密
     *
     * @param text 密文
     * @return 明文
     */
    public static String decryptAsString(String text) {
        return new String(decrypt(text), StandardCharsets.UTF_8);
    }

    /**
     * 解密
     *
     * @param text 密文
     * @return 明文
     */
    public static String decryptAsString(byte[] text) {
        return new String(decrypt(text), StandardCharsets.UTF_8);
    }

    /**
     * 验证加密结果
     *
     * @param plain 明文
     * @param text  密文
     * @return 是否成功
     */
    public static boolean verify(String plain, String text) {
        try {
            return plain.equals(decryptAsString(text));
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * 验证加密结果
     *
     * @param plain 明文
     * @param text  密文
     * @return 是否成功
     */
    public static boolean verify(byte[] plain, byte[] text) {
        try {
            byte[] decrypted = decrypt(text);
            if (plain.length != decrypted.length) {
                return false;
            }
            for (int i = 0; i < plain.length; i++) {
                if (plain[i] != decrypted[i]) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}