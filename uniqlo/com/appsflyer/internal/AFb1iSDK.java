package com.appsflyer.internal;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class AFb1iSDK implements AFb1tSDK {
    private final AFd1nSDK valueOf;

    public AFb1iSDK(AFd1nSDK aFd1nSDK) {
        this.valueOf = aFd1nSDK;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static AFb1qSDK valueOf(File file) {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2 = null;
        try {
            inputStreamReader = new InputStreamReader(new FileInputStream(file), Charset.defaultCharset());
            try {
                try {
                    char[] cArr = new char[(int) file.length()];
                    inputStreamReader.read(cArr);
                    AFb1qSDK aFb1qSDK = new AFb1qSDK(cArr);
                    aFb1qSDK.AFInAppEventType = file.getName();
                    try {
                        inputStreamReader.close();
                    } catch (IOException e10) {
                        AFLogger.afErrorLogForExcManagerOnly("could not close load reader", e10);
                    }
                    return aFb1qSDK;
                } catch (Exception e11) {
                    e = e11;
                    AFLogger.afErrorLogForExcManagerOnly("error while loading request from cache", e);
                    if (inputStreamReader != null) {
                        try {
                            inputStreamReader.close();
                        } catch (IOException e12) {
                            AFLogger.afErrorLogForExcManagerOnly("could not close load reader", e12);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader2 = inputStreamReader;
                if (inputStreamReader2 != null) {
                    try {
                        inputStreamReader2.close();
                    } catch (IOException e13) {
                        AFLogger.afErrorLogForExcManagerOnly("could not close load reader", e13);
                    }
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            inputStreamReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (inputStreamReader2 != null) {
            }
            throw th;
        }
    }

    @Override // com.appsflyer.internal.AFb1tSDK
    @NonNull
    public final List<AFb1qSDK> AFInAppEventParameterName() {
        File[] listFiles;
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(this.valueOf.AFKeystoreWrapper.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
            }
            listFiles = file.listFiles();
        } catch (Exception e10) {
            AFLogger.afErrorLog("CACHE: Could not get cached requests", e10);
        }
        if (listFiles == null) {
            return arrayList;
        }
        for (File file2 : listFiles) {
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1bSDK aFg1bSDK = AFg1bSDK.CACHE;
            StringBuilder sb2 = new StringBuilder("Found cached request");
            sb2.append(file2.getName());
            aFLogger.i(aFg1bSDK, sb2.toString());
            arrayList.add(valueOf(file2));
        }
        return arrayList;
    }

    @Override // com.appsflyer.internal.AFb1tSDK
    public final void AFInAppEventType() {
        try {
            if (new File(this.valueOf.AFKeystoreWrapper.getFilesDir(), "AFRequestCache").exists()) {
                return;
            }
            new File(this.valueOf.AFKeystoreWrapper.getFilesDir(), "AFRequestCache").mkdir();
        } catch (Exception e10) {
            AFLogger.afErrorLog("CACHE: Could not create cache directory", e10);
        }
    }

    @Override // com.appsflyer.internal.AFb1tSDK
    public final void AFKeystoreWrapper() {
        try {
            File file = new File(this.valueOf.AFKeystoreWrapper.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
                return;
            }
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return;
            }
            for (File file2 : listFiles) {
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1bSDK aFg1bSDK = AFg1bSDK.CACHE;
                StringBuilder sb2 = new StringBuilder("Found cached request");
                sb2.append(file2.getName());
                aFLogger.i(aFg1bSDK, sb2.toString());
                StringBuilder sb3 = new StringBuilder("Deleting ");
                sb3.append(file2.getName());
                sb3.append(" from cache");
                aFLogger.i(aFg1bSDK, sb3.toString());
                file2.delete();
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog("CACHE: Could not cache request", e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.appsflyer.internal.AFb1tSDK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String AFInAppEventType(AFb1qSDK aFb1qSDK) {
        OutputStreamWriter outputStreamWriter;
        StringWriter stringWriter = 0;
        try {
            try {
                File file = new File(this.valueOf.AFKeystoreWrapper.getFilesDir(), "AFRequestCache");
                if (!file.exists()) {
                    file.mkdir();
                    return null;
                }
                File[] listFiles = file.listFiles();
                if (listFiles != null && listFiles.length > 40) {
                    AFLogger.INSTANCE.i(AFg1bSDK.CACHE, "reached cache limit, not caching request");
                    return null;
                }
                AFLogger aFLogger = AFLogger.INSTANCE;
                AFg1bSDK aFg1bSDK = AFg1bSDK.CACHE;
                StringBuilder sb2 = new StringBuilder("caching request with URL: ");
                sb2.append(aFb1qSDK.AFKeystoreWrapper);
                aFLogger.i(aFg1bSDK, sb2.toString());
                String l10 = Long.toString(System.currentTimeMillis());
                File file2 = new File(new File(this.valueOf.AFKeystoreWrapper.getFilesDir(), "AFRequestCache"), l10);
                file2.createNewFile();
                outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file2.getPath(), true), Charset.defaultCharset());
                try {
                    outputStreamWriter.write("version=");
                    outputStreamWriter.write(aFb1qSDK.AFInAppEventParameterName);
                    outputStreamWriter.write(10);
                    outputStreamWriter.write("url=");
                    outputStreamWriter.write(aFb1qSDK.AFKeystoreWrapper);
                    outputStreamWriter.write(10);
                    outputStreamWriter.write("data=");
                    outputStreamWriter.write(Base64.encodeToString(aFb1qSDK.AFInAppEventParameterName(), 2));
                    outputStreamWriter.write(10);
                    AFf1ySDK aFf1ySDK = aFb1qSDK.values;
                    if (aFf1ySDK != null) {
                        outputStreamWriter.write("type=");
                        outputStreamWriter.write(aFf1ySDK.name());
                        outputStreamWriter.write(10);
                    }
                    outputStreamWriter.flush();
                    aFLogger.i(aFg1bSDK, "done, cacheKey: ".concat(String.valueOf(l10)));
                    try {
                        outputStreamWriter.close();
                    } catch (IOException e10) {
                        AFLogger.afErrorLogForExcManagerOnly("could not close cache writer", e10);
                    }
                    return l10;
                } catch (Exception e11) {
                    e = e11;
                    AFLogger.afErrorLog("CACHE: Could not cache request", e);
                    if (outputStreamWriter != null) {
                        try {
                            outputStreamWriter.close();
                        } catch (IOException e12) {
                            AFLogger.afErrorLogForExcManagerOnly("could not close cache writer", e12);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                stringWriter = "AFRequestCache";
                if (stringWriter != 0) {
                    try {
                        stringWriter.close();
                    } catch (IOException e13) {
                        AFLogger.afErrorLogForExcManagerOnly("could not close cache writer", e13);
                    }
                }
                throw th;
            }
        } catch (Exception e14) {
            e = e14;
            outputStreamWriter = null;
        } catch (Throwable th3) {
            th = th3;
            if (stringWriter != 0) {
            }
            throw th;
        }
    }

    @Override // com.appsflyer.internal.AFb1tSDK
    public final boolean valueOf(String str) {
        File file = new File(new File(this.valueOf.AFKeystoreWrapper.getFilesDir(), "AFRequestCache"), str);
        AFLogger aFLogger = AFLogger.INSTANCE;
        AFg1bSDK aFg1bSDK = AFg1bSDK.CACHE;
        StringBuilder sb2 = new StringBuilder("Deleting ");
        sb2.append(str);
        sb2.append(" from cache");
        aFLogger.i(aFg1bSDK, sb2.toString());
        if (!file.exists()) {
            return true;
        }
        try {
            return file.delete();
        } catch (Exception e10) {
            StringBuilder sb3 = new StringBuilder("CACHE: Could not delete ");
            sb3.append(str);
            sb3.append(" from cache");
            AFLogger.afErrorLog(sb3.toString(), e10);
            return false;
        }
    }
}
