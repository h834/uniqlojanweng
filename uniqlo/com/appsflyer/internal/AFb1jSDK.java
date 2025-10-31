package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.security.SecureRandom;

/* loaded from: classes.dex */
public final class AFb1jSDK {
    private static String values;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String AFInAppEventType(File file) {
        byte[] bArr;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        byte[] bArr2 = null;
        randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
            } catch (IOException e10) {
                e = e10;
                bArr = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bArr2 = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr2);
            randomAccessFile.close();
            try {
                randomAccessFile.close();
            } catch (IOException e11) {
                AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e11);
            }
        } catch (IOException e12) {
            e = e12;
            bArr = bArr2;
            randomAccessFile2 = randomAccessFile;
            AFLogger.afErrorLog("Exception while reading InstallationFile: ", e);
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException e13) {
                    AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e13);
                }
            }
            bArr2 = bArr;
            if (bArr2 == null) {
            }
            return new String(bArr2, Charset.defaultCharset());
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException e14) {
                    AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e14);
                }
            }
            throw th;
        }
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return new String(bArr2, Charset.defaultCharset());
    }

    public static synchronized String AFInAppEventType(AFd1nSDK aFd1nSDK, AFd1pSDK aFd1pSDK) {
        synchronized (AFb1jSDK.class) {
            if (aFd1nSDK.AFKeystoreWrapper == null) {
                return values;
            }
            if (values == null) {
                String AFKeystoreWrapper = aFd1pSDK.AFKeystoreWrapper("AF_INSTALLATION", (String) null);
                if (AFKeystoreWrapper != null) {
                    values = AFKeystoreWrapper;
                } else {
                    try {
                        File file = new File(aFd1nSDK.AFKeystoreWrapper.getFilesDir(), "AF_INSTALLATION");
                        if (!file.exists()) {
                            long currentTimeMillis = System.currentTimeMillis();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(currentTimeMillis);
                            sb2.append("-");
                            sb2.append(Math.abs(new SecureRandom().nextLong()));
                            values = sb2.toString();
                        } else {
                            values = AFInAppEventType(file);
                            file.delete();
                        }
                        aFd1pSDK.AFInAppEventParameterName("AF_INSTALLATION", values);
                    } catch (Exception e10) {
                        AFLogger.afErrorLog("Error getting AF unique ID", e10);
                    }
                }
                if (values != null) {
                    AppsFlyerProperties.getInstance().set("uid", values);
                }
            }
            return values;
        }
    }
}
