package vp;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import io.objectbox.BoxStore;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;

/* compiled from: NativeLibraryLoader.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f33623a = 0;

    /* JADX WARN: Code restructure failed: missing block: B:97:0x00b3, code lost:
    
        if (r12.startsWith("armv6") != false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x016d A[Catch: UnsatisfiedLinkError -> 0x01aa, TRY_LEAVE, TryCatch #1 {UnsatisfiedLinkError -> 0x01aa, blocks: (B:8:0x0162, B:10:0x016d, B:25:0x019f, B:27:0x01a5, B:30:0x01a9, B:15:0x0177, B:17:0x017d, B:21:0x0181), top: B:7:0x0162, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0134  */
    static {
        String str;
        String str2;
        boolean z10;
        String format;
        String[] strArr;
        String[] strArr2;
        String str3;
        File file;
        String str4;
        String b9;
        String property = System.getProperty("java.vendor");
        String lowerCase = System.getProperty("os.name").toLowerCase();
        boolean contains = property.contains("Android");
        try {
            if (!contains) {
                if (lowerCase.contains("mac")) {
                    str = "libobjectbox-jni-macos.dylib";
                    a("libobjectbox-jni-macos.dylib");
                    str2 = "objectbox-jni-macos";
                } else {
                    String property2 = System.getProperty("os.arch");
                    String str5 = "x64";
                    if (property2 != null) {
                        property2 = property2.toLowerCase();
                        if (property2.equalsIgnoreCase("amd64") || property2.equalsIgnoreCase("x86_64")) {
                            str4 = "x64";
                        } else if (property2.equalsIgnoreCase("x86")) {
                            str4 = "x86";
                        } else {
                            str4 = "arm64";
                            if (!"aarch64".equals(property2) && !property2.startsWith("armv8") && !property2.startsWith("arm64")) {
                                if (property2.startsWith("arm")) {
                                    str4 = "armv7";
                                    if (!property2.startsWith("armv7") && !property2.startsWith("armeabi-v7")) {
                                        if (!property2.startsWith("armv6")) {
                                            if ("arm".equals(property2) && (b9 = b()) != null) {
                                                String lowerCase2 = b9.toLowerCase();
                                                if (!lowerCase2.startsWith("armv7")) {
                                                }
                                            }
                                            str4 = null;
                                        }
                                        str4 = "armv6";
                                    }
                                    if (str4 == null) {
                                        System.err.printf("[ObjectBox] 32-bit ARM os.arch unknown (will use %s), please report this to us: os.arch=%s, machine=%s%n", "armv6", property2, b());
                                        str4 = "armv6";
                                    }
                                }
                            }
                        }
                        if (str4 == null) {
                            String property3 = System.getProperty("sun.arch.data.model");
                            if (!"64".equals(property3)) {
                                if ("32".equals(property3)) {
                                    str5 = "x86";
                                } else {
                                    str5 = "unknown";
                                }
                            }
                            System.err.printf("[ObjectBox] os.arch unknown (will use %s), please report this to us: os.arch=%s, model=%s, machine=%s%n", str5, property2, property3, b());
                            str4 = str5;
                        }
                        String concat = "-".concat(str4);
                        if (!lowerCase.contains("windows")) {
                            str2 = a0.a.k("objectbox-jni-windows", concat);
                            str = str2 + ".dll";
                            a(str);
                        } else if (lowerCase.contains("linux")) {
                            String k10 = a0.a.k("objectbox-jni-linux", concat);
                            String str6 = "lib" + k10 + ".so";
                            a(str6);
                            str2 = k10;
                            str = str6;
                            z10 = true;
                            file = new File(str);
                            if (file.exists()) {
                                System.load(file.getAbsolutePath());
                                return;
                            }
                            try {
                                if (contains) {
                                    if (!c()) {
                                        System.loadLibrary(str2);
                                    }
                                } else {
                                    System.err.println("File not available: " + file.getAbsolutePath());
                                    System.loadLibrary(str2);
                                }
                                return;
                            } catch (UnsatisfiedLinkError e10) {
                                if (!contains && z10) {
                                    if (!c()) {
                                        System.loadLibrary("objectbox-jni");
                                        return;
                                    }
                                    return;
                                }
                                throw e10;
                            }
                        }
                    }
                    str4 = null;
                    if (str4 == null) {
                    }
                    String concat2 = "-".concat(str4);
                    if (!lowerCase.contains("windows")) {
                    }
                }
                z10 = false;
                file = new File(str);
                if (file.exists()) {
                }
            }
            file = new File(str);
            if (file.exists()) {
            }
        } catch (UnsatisfiedLinkError e11) {
            String property4 = System.getProperty("os.arch");
            if (contains) {
                Object[] objArr = new Object[4];
                objArr[0] = property;
                objArr[1] = lowerCase;
                objArr[2] = property4;
                try {
                    strArr = null;
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
                    strArr = null;
                }
                try {
                    strArr2 = (String[]) Class.forName("android.os.Build").getField("SUPPORTED_ABIS").get(null);
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused2) {
                    strArr2 = strArr;
                    if (strArr2 == null) {
                    }
                    objArr[3] = str3;
                    format = String.format("[ObjectBox] Android failed to load native library, check your APK/App Bundle includes a supported ABI or use ReLinker https://docs.objectbox.io/android/app-bundle-and-split-apk (vendor=%s,os=%s,os.arch=%s,SUPPORTED_ABIS=%s)", objArr);
                    throw new LinkageError(format, e11);
                }
                if (strArr2 == null) {
                    str3 = Arrays.toString(strArr2);
                } else {
                    str3 = "";
                }
                objArr[3] = str3;
                format = String.format("[ObjectBox] Android failed to load native library, check your APK/App Bundle includes a supported ABI or use ReLinker https://docs.objectbox.io/android/app-bundle-and-split-apk (vendor=%s,os=%s,os.arch=%s,SUPPORTED_ABIS=%s)", objArr);
            } else {
                format = String.format("[ObjectBox] Loading native library failed, please report this to us: vendor=%s,os=%s,os.arch=%s,model=%s,linux=%s,machine=%s", property, lowerCase, property4, System.getProperty("sun.arch.data.model"), Boolean.valueOf(z10), b());
            }
            throw new LinkageError(format, e11);
        }
        str = "objectbox-jni.so";
        str2 = "objectbox-jni";
        z10 = true;
    }

    public static void a(String str) {
        String k10 = a0.a.k("/native/", str);
        URL resource = c.class.getResource(k10);
        if (resource == null) {
            System.err.println("Not available in classpath: " + k10);
            return;
        }
        File file = new File(str);
        try {
            URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(resource.openConnection());
            int contentLength = uRLConnection.getContentLength();
            long lastModified = uRLConnection.getLastModified();
            if (!file.exists() || file.length() != contentLength || file.lastModified() != lastModified) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(uRLConnection.getInputStream());
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int read = bufferedInputStream.read(bArr);
                            if (read == -1) {
                                try {
                                    break;
                                } catch (IOException unused) {
                                }
                            } else {
                                bufferedOutputStream.write(bArr, 0, read);
                            }
                        }
                        if (lastModified > 0) {
                            file.setLastModified(lastModified);
                        }
                    } finally {
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                } finally {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused3) {
                    }
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public static String b() {
        String str = null;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("uname -m").getInputStream()));
            str = bufferedReader.readLine();
            bufferedReader.close();
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    public static boolean c() {
        Object obj;
        Object obj2;
        Object obj3 = BoxStore.A;
        synchronized (BoxStore.class) {
            obj = BoxStore.A;
        }
        if (obj == null) {
            return false;
        }
        try {
            Class<?> cls = Class.forName("android.content.Context");
            synchronized (BoxStore.class) {
            }
            Method method = Class.forName("com.getkeepsafe.relinker.ReLinker").getMethod("loadLibrary", cls, String.class, String.class);
            Object[] objArr = new Object[3];
            synchronized (BoxStore.class) {
                obj2 = BoxStore.A;
            }
            objArr[0] = obj2;
            objArr[1] = "objectbox-jni";
            objArr[2] = "3.5.1";
            method.invoke(null, objArr);
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }
}
