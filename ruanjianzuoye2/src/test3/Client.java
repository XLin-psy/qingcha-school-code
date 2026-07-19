package test3;

class FileReader {
    public String read(String fileNameSrc) throws Exception {
        System.out.println("读取源文件...");
        // 这里只是模拟文件读取，实际应该读取文件内容
        // throw new Exception("读取文件时发生错误"); // 用于测试异常情况
        return fileNameSrc;
    }
}

class CipherMachine {
    public String encrypt(String plainText) throws Exception {
        System.out.println("文件加密...");
        // 这里只是模拟加密过程，实际应该进行真正的加密操作
        // throw new Exception("加密时发生错误"); // 用于测试异常情况
        return plainText;
    }
}

class FileWriter {
    public void write(String encryptText, String fileNameDes) throws Exception {
        System.out.println("保存文件...");
        // 这里只是模拟文件写入，实际应该写入文件内容
        // throw new Exception("保存文件时发生错误"); // 用于测试异常情况
    }
}

class EncryptFacade {
    private FileReader reader;
    private CipherMachine cipher;
    private FileWriter writer;

    public EncryptFacade() {
        reader = new FileReader();
        cipher = new CipherMachine();
        writer = new FileWriter();
    }

    public void fileEncrypt(String fileNameSrc, String fileNameDes) {
        try {
            String plainStr = reader.read(fileNameSrc);
            String encryptStr = cipher.encrypt(plainStr);
            writer.write(encryptStr, fileNameDes);
            System.out.println("文件加密并保存成功。");
        } catch (Exception e) {
            System.out.println("文件加密过程中发生错误：" + e.getMessage());
        }
    }
}

public class Client {
    public static void main(String args[]) {
        EncryptFacade ef = new EncryptFacade();
        ef.fileEncrypt("D:/IDEA/ruanjianzuoye2/src/test3/外观模式/1.txt", "D:/IDEA/ruanjianzuoye2/src/test3/外观模式/2.txt");
    }
}

