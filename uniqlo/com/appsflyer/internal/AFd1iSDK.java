package com.appsflyer.internal;

import android.content.Context;
import android.util.Base64;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFd1jSDK;
import com.appsflyer.internal.AFe1wSDK;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.n0;
import zr.q;
import zr.z;

/* loaded from: classes.dex */
public final class AFd1iSDK implements AFd1hSDK {

    @NotNull
    private final AFd1nSDK AFKeystoreWrapper;

    public AFd1iSDK(@NotNull AFd1nSDK aFd1nSDK) {
        Intrinsics.checkNotNullParameter(aFd1nSDK, "");
        this.AFKeystoreWrapper = aFd1nSDK;
    }

    private final File AFInAppEventParameterName() {
        Context context = this.AFKeystoreWrapper.AFKeystoreWrapper;
        if (context == null) {
            return null;
        }
        File file = new File(context.getFilesDir(), "AFExceptionsCache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067 A[Catch: all -> 0x0077, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:9:0x0018, B:23:0x0067, B:25:0x006a, B:30:0x0048, B:32:0x006d, B:34:0x0073, B:11:0x001a, B:13:0x0020, B:15:0x002e, B:17:0x0041), top: B:2:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a A[SYNTHETIC] */
    @Override // com.appsflyer.internal.AFd1hSDK
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<AFd1jSDK> AFInAppEventType() {
        List<AFd1jSDK> list;
        File[] listFiles;
        ArrayList arrayList;
        File[] listFiles2;
        synchronized (this) {
            File AFInAppEventParameterName = AFInAppEventParameterName();
            list = null;
            if (AFInAppEventParameterName != null && (listFiles = AFInAppEventParameterName.listFiles()) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (File file : listFiles) {
                    try {
                        listFiles2 = file.listFiles();
                    } catch (Throwable th2) {
                        AFLogger aFLogger = AFLogger.INSTANCE;
                        AFg1bSDK aFg1bSDK = AFg1bSDK.EXCEPTION_MANAGER;
                        StringBuilder sb2 = new StringBuilder("Could not get stored exceptions\n ");
                        sb2.append(th2.getMessage());
                        AFg1cSDK.v$default(aFLogger, aFg1bSDK, sb2.toString(), false, 4, null);
                    }
                    if (listFiles2 != null) {
                        Intrinsics.checkNotNullExpressionValue(listFiles2, "");
                        arrayList = new ArrayList();
                        for (File file2 : listFiles2) {
                            AFd1jSDK.AFa1zSDK aFa1zSDK = AFd1jSDK.AFa1zSDK;
                            Intrinsics.checkNotNullExpressionValue(file2, "");
                            AFd1jSDK values = AFd1jSDK.AFa1zSDK.values(js.e.a(file2));
                            if (values != null) {
                                arrayList.add(values);
                            }
                        }
                        if (arrayList == null) {
                            arrayList2.add(arrayList);
                        }
                    }
                    arrayList = null;
                    if (arrayList == null) {
                    }
                }
                list = q.j(arrayList2);
            }
            if (list == null) {
                list = b0.f39229a;
            }
        }
        return list;
    }

    @Override // com.appsflyer.internal.AFd1hSDK
    public final boolean AFKeystoreWrapper() {
        return AFKeystoreWrapper(new String[0]);
    }

    @Override // com.appsflyer.internal.AFd1hSDK
    public final int valueOf() {
        Iterator<T> it = AFInAppEventType().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += ((AFd1jSDK) it.next()).AFKeystoreWrapper;
        }
        return i10;
    }

    @Override // com.appsflyer.internal.AFd1hSDK
    public final boolean AFKeystoreWrapper(@NotNull String... strArr) {
        boolean z10;
        Intrinsics.checkNotNullParameter(strArr, "");
        synchronized (this) {
            File AFInAppEventParameterName = AFInAppEventParameterName();
            z10 = true;
            if (AFInAppEventParameterName != null) {
                if (strArr.length == 0) {
                    AFg1cSDK.v$default(AFLogger.INSTANCE, AFg1bSDK.EXCEPTION_MANAGER, "delete all exceptions", false, 4, null);
                    z10 = js.g.d(AFInAppEventParameterName);
                } else {
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFg1bSDK aFg1bSDK = AFg1bSDK.EXCEPTION_MANAGER;
                    StringBuilder sb2 = new StringBuilder("delete all exceptions except for: ");
                    sb2.append(zr.m.j(strArr, ", ", null, null, 62));
                    AFg1cSDK.v$default(aFLogger, aFg1bSDK, sb2.toString(), false, 4, null);
                    File[] listFiles = AFInAppEventParameterName.listFiles();
                    if (listFiles != null) {
                        Intrinsics.checkNotNullExpressionValue(listFiles, "");
                        ArrayList arrayList = new ArrayList();
                        for (File file : listFiles) {
                            if (!zr.m.g(file.getName(), strArr)) {
                                arrayList.add(file);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(q.i(arrayList));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            File file2 = (File) it.next();
                            Intrinsics.checkNotNullExpressionValue(file2, "");
                            arrayList2.add(Boolean.valueOf(js.g.d(file2)));
                        }
                        Set R = z.R(arrayList2);
                        if (R.isEmpty()) {
                            R = n0.b(Boolean.TRUE);
                        }
                        if (R.size() != 1 || !((Boolean) z.s(R)).booleanValue()) {
                            z10 = false;
                        }
                    }
                }
            }
        }
        return z10;
    }

    @Override // com.appsflyer.internal.AFd1hSDK
    public final void valueOf(int i10, int i11) {
        File[] listFiles;
        synchronized (this) {
            File AFInAppEventParameterName = AFInAppEventParameterName();
            if (AFInAppEventParameterName != null && (listFiles = AFInAppEventParameterName.listFiles()) != null) {
                Intrinsics.checkNotNullExpressionValue(listFiles, "");
                ArrayList arrayList = new ArrayList();
                for (File file : listFiles) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "");
                    int AFInAppEventParameterName2 = AFc1sSDK.AFInAppEventParameterName(name);
                    if (!(i10 <= AFInAppEventParameterName2 && AFInAppEventParameterName2 <= i11)) {
                        arrayList.add(file);
                    }
                }
                ArrayList arrayList2 = new ArrayList(q.i(arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    Intrinsics.checkNotNullExpressionValue(file2, "");
                    arrayList2.add(Boolean.valueOf(js.g.d(file2)));
                }
            }
            Unit unit = Unit.f21786a;
        }
    }

    @Override // com.appsflyer.internal.AFd1hSDK
    public final String AFInAppEventParameterName(@NotNull Throwable th2, @NotNull String str) {
        String str2;
        File file;
        AFd1jSDK values;
        Intrinsics.checkNotNullParameter(th2, "");
        Intrinsics.checkNotNullParameter(str, "");
        synchronized (this) {
            File AFInAppEventParameterName = AFInAppEventParameterName();
            str2 = null;
            if (AFInAppEventParameterName != null) {
                file = new File(AFInAppEventParameterName, "6.14.2");
                if (!file.exists()) {
                    file.mkdirs();
                }
            } else {
                file = null;
            }
            if (file != null) {
                try {
                    Intrinsics.checkNotNullParameter(th2, "");
                    Intrinsics.checkNotNullParameter(str, "");
                    StringBuilder sb2 = new StringBuilder();
                    Intrinsics.checkNotNullParameter(th2, "");
                    String name = th2.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "");
                    sb2.append(name);
                    sb2.append(": ");
                    sb2.append(str);
                    String obj = sb2.toString();
                    Intrinsics.checkNotNullParameter(th2, "");
                    Intrinsics.checkNotNullParameter(th2, "");
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(th2);
                    sb3.append('\n');
                    sb3.append(z.z(AFe1wSDK.AFInAppEventParameterName(th2), "\n", null, null, AFe1wSDK.AnonymousClass1.AFInAppEventParameterName, 30));
                    String obj2 = sb3.toString();
                    Intrinsics.checkNotNullParameter(obj2, "");
                    AFd1jSDK aFd1jSDK = new AFd1jSDK(obj, AFe1ySDK.valueOf(obj2, "SHA-256"), yr.a.b(th2), 0, 8, null);
                    String str3 = aFd1jSDK.AFInAppEventParameterName;
                    File file2 = new File(file, str3);
                    if (file2.exists() && (values = AFd1jSDK.AFa1zSDK.values(js.e.a(file2))) != null) {
                        values.AFKeystoreWrapper++;
                        aFd1jSDK = values;
                    }
                    StringBuilder sb4 = new StringBuilder("label=");
                    String str4 = aFd1jSDK.AFInAppEventType;
                    Intrinsics.checkNotNullParameter(str4, "");
                    Charset charset = Charsets.UTF_8;
                    byte[] bytes = str4.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, "");
                    sb4.append(Base64.encodeToString(bytes, 2));
                    sb4.append("\nhashName=");
                    String str5 = aFd1jSDK.AFInAppEventParameterName;
                    Intrinsics.checkNotNullParameter(str5, "");
                    byte[] bytes2 = str5.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "");
                    sb4.append(Base64.encodeToString(bytes2, 2));
                    sb4.append("\nstackTrace=");
                    String str6 = aFd1jSDK.values;
                    Intrinsics.checkNotNullParameter(str6, "");
                    byte[] bytes3 = str6.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes3, "");
                    sb4.append(Base64.encodeToString(bytes3, 2));
                    sb4.append("\nc=");
                    sb4.append(aFd1jSDK.AFKeystoreWrapper);
                    js.e.c(file2, sb4.toString());
                    str2 = str3;
                } catch (Exception e10) {
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFg1bSDK aFg1bSDK = AFg1bSDK.EXCEPTION_MANAGER;
                    StringBuilder sb5 = new StringBuilder("Could not cache exception\n ");
                    sb5.append(e10.getMessage());
                    AFg1cSDK.v$default(aFLogger, aFg1bSDK, sb5.toString(), false, 4, null);
                }
            }
        }
        return str2;
    }
}
