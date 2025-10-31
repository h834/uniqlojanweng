package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.Executor;
import l4.e;

/* compiled from: ProfileInstaller.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5427a = new a();

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public static final b f5428b = new b();

    /* compiled from: ProfileInstaller.java */
    /* loaded from: classes.dex */
    public class b implements InterfaceC0054c {
        @Override // androidx.profileinstaller.c.InterfaceC0054c
        public final void a() {
            Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
        }

        @Override // androidx.profileinstaller.c.InterfaceC0054c
        public final void b(int i10, Object obj) {
            String str;
            switch (i10) {
                case 1:
                    str = "RESULT_INSTALL_SUCCESS";
                    break;
                case 2:
                    str = "RESULT_ALREADY_INSTALLED";
                    break;
                case 3:
                    str = "RESULT_UNSUPPORTED_ART_VERSION";
                    break;
                case 4:
                    str = "RESULT_NOT_WRITABLE";
                    break;
                case 5:
                    str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    break;
                case 6:
                    str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    break;
                case 7:
                    str = "RESULT_IO_EXCEPTION";
                    break;
                case 8:
                    str = "RESULT_PARSE_EXCEPTION";
                    break;
                case 9:
                default:
                    str = "";
                    break;
                case 10:
                    str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    break;
                case 11:
                    str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    break;
            }
            if (i10 != 6 && i10 != 7 && i10 != 8) {
                Log.d("ProfileInstaller", str);
            } else {
                Log.e("ProfileInstaller", str, (Throwable) obj);
            }
        }
    }

    /* compiled from: ProfileInstaller.java */
    /* renamed from: androidx.profileinstaller.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0054c {
        void a();

        void b(int i10, Object obj);
    }

    public static void a(@NonNull PackageInfo packageInfo, @NonNull File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x016b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x028c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x021a  */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(@NonNull Context context, @NonNull Executor executor, @NonNull InterfaceC0054c interfaceC0054c, boolean z10) {
        boolean z11;
        FileInputStream fileInputStream;
        int i10;
        l4.a[] aVarArr;
        l4.a[] aVarArr2;
        boolean z12;
        androidx.profileinstaller.b bVar;
        FileInputStream a10;
        l4.a[] aVarArr3;
        byte[] bArr;
        boolean z13;
        ByteArrayInputStream byteArrayInputStream;
        FileOutputStream fileOutputStream;
        Throwable th2;
        byte[] bArr2;
        boolean z14;
        boolean z15;
        boolean z16;
        byte[] bArr3;
        ByteArrayOutputStream byteArrayOutputStream;
        boolean z17;
        boolean z18;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z10) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            if (readLong == packageInfo.lastUpdateTime) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            if (z18) {
                                interfaceC0054c.b(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                        z18 = false;
                    }
                    if (z18) {
                        Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                        d.c(context, false);
                        return;
                    }
                }
                z18 = false;
                if (z18) {
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i11 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            androidx.profileinstaller.b bVar2 = r5;
            androidx.profileinstaller.b bVar3 = new androidx.profileinstaller.b(assets, executor, interfaceC0054c, name, file2);
            byte[] bArr4 = bVar2.f5422c;
            if (bArr4 == null) {
                bVar2.b(3, Integer.valueOf(i11));
            } else if (!file2.canWrite()) {
                bVar2.b(4, null);
            } else {
                bVar2.f5425f = true;
                z11 = true;
                if (z11) {
                    z14 = true;
                    z15 = false;
                } else {
                    ?? r42 = "This device doesn't support aot. Did you call deviceSupportsAotProfile()?";
                    if (bVar2.f5425f) {
                        byte[] bArr5 = e.f22164a;
                        if (bArr4 != null) {
                            try {
                                try {
                                    fileInputStream = bVar2.a(assets, "dexopt/baseline.prof");
                                } catch (FileNotFoundException e10) {
                                    interfaceC0054c.b(6, e10);
                                    fileInputStream = null;
                                    if (fileInputStream != null) {
                                    }
                                    aVarArr2 = bVar2.f5426g;
                                    if (aVarArr2 != null) {
                                    }
                                    InterfaceC0054c interfaceC0054c2 = bVar2.f5421b;
                                    aVarArr3 = bVar2.f5426g;
                                    if (aVarArr3 != null) {
                                    }
                                    bArr = bVar2.h;
                                    if (bArr == null) {
                                    }
                                    z15 = false;
                                    z14 = z16;
                                    if (z15) {
                                    }
                                    if (!z15) {
                                    }
                                    z17 = false;
                                    d.c(context, z17);
                                } catch (IOException e11) {
                                    interfaceC0054c.b(7, e11);
                                    fileInputStream = null;
                                    if (fileInputStream != null) {
                                    }
                                    aVarArr2 = bVar2.f5426g;
                                    if (aVarArr2 != null) {
                                    }
                                    InterfaceC0054c interfaceC0054c22 = bVar2.f5421b;
                                    aVarArr3 = bVar2.f5426g;
                                    if (aVarArr3 != null) {
                                    }
                                    bArr = bVar2.h;
                                    if (bArr == null) {
                                    }
                                    z15 = false;
                                    z14 = z16;
                                    if (z15) {
                                    }
                                    if (!z15) {
                                    }
                                    z17 = false;
                                    d.c(context, z17);
                                }
                                if (fileInputStream != null) {
                                    try {
                                        try {
                                        } catch (IOException e12) {
                                            i10 = 7;
                                            interfaceC0054c.b(7, e12);
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e13) {
                                                interfaceC0054c.b(i10, e13);
                                            }
                                            aVarArr = null;
                                            bVar2.f5426g = aVarArr;
                                            aVarArr2 = bVar2.f5426g;
                                            if (aVarArr2 != null) {
                                            }
                                            InterfaceC0054c interfaceC0054c222 = bVar2.f5421b;
                                            aVarArr3 = bVar2.f5426g;
                                            if (aVarArr3 != null) {
                                                if (!bVar2.f5425f) {
                                                }
                                            }
                                            bArr = bVar2.h;
                                            if (bArr == null) {
                                            }
                                            z15 = false;
                                            z14 = z16;
                                            if (z15) {
                                            }
                                            if (!z15) {
                                            }
                                            z17 = false;
                                            d.c(context, z17);
                                        }
                                    } catch (IllegalStateException e14) {
                                        interfaceC0054c.b(8, e14);
                                        i10 = 7;
                                        fileInputStream.close();
                                        aVarArr = null;
                                        bVar2.f5426g = aVarArr;
                                        aVarArr2 = bVar2.f5426g;
                                        if (aVarArr2 != null) {
                                        }
                                        InterfaceC0054c interfaceC0054c2222 = bVar2.f5421b;
                                        aVarArr3 = bVar2.f5426g;
                                        if (aVarArr3 != null) {
                                        }
                                        bArr = bVar2.h;
                                        if (bArr == null) {
                                        }
                                        z15 = false;
                                        z14 = z16;
                                        if (z15) {
                                        }
                                        if (!z15) {
                                        }
                                        z17 = false;
                                        d.c(context, z17);
                                    }
                                    if (Arrays.equals(bArr5, l4.b.b(fileInputStream, 4))) {
                                        aVarArr = e.h(fileInputStream, l4.b.b(fileInputStream, 4), bVar2.f5424e);
                                        try {
                                            fileInputStream.close();
                                        } catch (IOException e15) {
                                            interfaceC0054c.b(7, e15);
                                        }
                                        bVar2.f5426g = aVarArr;
                                    } else {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                }
                                aVarArr2 = bVar2.f5426g;
                                if (aVarArr2 != null) {
                                    int i12 = Build.VERSION.SDK_INT;
                                    if (i12 <= 33) {
                                        switch (i12) {
                                            case 31:
                                            case 32:
                                            case 33:
                                                z12 = true;
                                                break;
                                        }
                                        if (z12) {
                                            try {
                                                a10 = bVar2.a(assets, "dexopt/baseline.profm");
                                            } catch (FileNotFoundException e16) {
                                                interfaceC0054c.b(9, e16);
                                            } catch (IOException e17) {
                                                interfaceC0054c.b(7, e17);
                                            } catch (IllegalStateException e18) {
                                                bVar2.f5426g = null;
                                                interfaceC0054c.b(8, e18);
                                            }
                                            if (a10 != null) {
                                                try {
                                                    if (Arrays.equals(e.f22165b, l4.b.b(a10, 4))) {
                                                        bVar2.f5426g = e.e(a10, l4.b.b(a10, 4), bArr4, aVarArr2);
                                                        a10.close();
                                                        bVar = bVar2;
                                                        if (bVar != null) {
                                                            bVar2 = bVar;
                                                        }
                                                    } else {
                                                        throw new IllegalStateException("Invalid magic");
                                                    }
                                                } finally {
                                                }
                                            } else {
                                                if (a10 != null) {
                                                    a10.close();
                                                }
                                                bVar = null;
                                                if (bVar != null) {
                                                }
                                            }
                                        }
                                    }
                                    z12 = false;
                                    if (z12) {
                                    }
                                }
                            } finally {
                            }
                        }
                        InterfaceC0054c interfaceC0054c22222 = bVar2.f5421b;
                        aVarArr3 = bVar2.f5426g;
                        if (aVarArr3 != null && (bArr3 = bVar2.f5422c) != null) {
                            if (!bVar2.f5425f) {
                                try {
                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                    try {
                                        byteArrayOutputStream.write(bArr5);
                                        byteArrayOutputStream.write(bArr3);
                                    } finally {
                                    }
                                } catch (IOException e19) {
                                    interfaceC0054c22222.b(7, e19);
                                } catch (IllegalStateException e20) {
                                    interfaceC0054c22222.b(8, e20);
                                }
                                if (!e.j(byteArrayOutputStream, bArr3, aVarArr3)) {
                                    interfaceC0054c22222.b(5, null);
                                    bVar2.f5426g = null;
                                    byteArrayOutputStream.close();
                                } else {
                                    bVar2.h = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    bVar2.f5426g = null;
                                }
                            } else {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                        }
                        bArr = bVar2.h;
                        if (bArr == null) {
                            z16 = true;
                        } else {
                            try {
                                if (bVar2.f5425f) {
                                    try {
                                        try {
                                            byteArrayInputStream = new ByteArrayInputStream(bArr);
                                            try {
                                                fileOutputStream = new FileOutputStream(bVar2.f5423d);
                                                try {
                                                    try {
                                                        bArr2 = new byte[512];
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        Throwable th4 = th;
                                                        try {
                                                            byteArrayInputStream.close();
                                                            throw th4;
                                                        } catch (Throwable th5) {
                                                            th4.addSuppressed(th5);
                                                            throw th4;
                                                        }
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                            }
                                        } catch (FileNotFoundException e21) {
                                            e = e21;
                                            r42 = 1;
                                            bVar2.b(6, e);
                                            z13 = r42;
                                            z15 = false;
                                            z14 = z16;
                                            if (z15) {
                                            }
                                            if (!z15) {
                                            }
                                            z17 = false;
                                            d.c(context, z17);
                                        } catch (IOException e22) {
                                            e = e22;
                                            r42 = 1;
                                            bVar2.b(7, e);
                                            z13 = r42;
                                            z15 = false;
                                            z14 = z16;
                                            if (z15) {
                                            }
                                            if (!z15) {
                                            }
                                            z17 = false;
                                            d.c(context, z17);
                                        }
                                    } catch (FileNotFoundException e23) {
                                        e = e23;
                                        bVar2.b(6, e);
                                        z13 = r42;
                                        z15 = false;
                                        z14 = z16;
                                        if (z15) {
                                        }
                                        if (!z15) {
                                        }
                                        z17 = false;
                                        d.c(context, z17);
                                    } catch (IOException e24) {
                                        e = e24;
                                        bVar2.b(7, e);
                                        z13 = r42;
                                        z15 = false;
                                        z14 = z16;
                                        if (z15) {
                                        }
                                        if (!z15) {
                                        }
                                        z17 = false;
                                        d.c(context, z17);
                                    }
                                    while (true) {
                                        int read = byteArrayInputStream.read(bArr2);
                                        if (read > 0) {
                                            try {
                                                fileOutputStream.write(bArr2, 0, read);
                                            } catch (Throwable th8) {
                                                th2 = th8;
                                                try {
                                                    fileOutputStream.close();
                                                    throw th2;
                                                } catch (Throwable th9) {
                                                    th2.addSuppressed(th9);
                                                    throw th2;
                                                }
                                            }
                                        } else {
                                            z14 = true;
                                            try {
                                                bVar2.b(1, null);
                                                fileOutputStream.close();
                                                byteArrayInputStream.close();
                                                bVar2.h = null;
                                                bVar2.f5426g = null;
                                                z15 = true;
                                                if (z15) {
                                                    a(packageInfo, filesDir);
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                                th2 = th;
                                                fileOutputStream.close();
                                                throw th2;
                                            }
                                        }
                                    }
                                } else {
                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                }
                            } finally {
                                bVar2.h = null;
                                bVar2.f5426g = false ? 1 : 0;
                            }
                        }
                        z15 = false;
                        z14 = z16;
                        if (z15) {
                        }
                    } else {
                        throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                    }
                }
                if (!z15 && z10) {
                    z17 = z14;
                } else {
                    z17 = false;
                }
                d.c(context, z17);
            }
            z11 = false;
            if (z11) {
            }
            if (!z15) {
            }
            z17 = false;
            d.c(context, z17);
        } catch (PackageManager.NameNotFoundException e25) {
            interfaceC0054c.b(7, e25);
            d.c(context, false);
        }
    }

    /* compiled from: ProfileInstaller.java */
    /* loaded from: classes.dex */
    public class a implements InterfaceC0054c {
        @Override // androidx.profileinstaller.c.InterfaceC0054c
        public final void a() {
        }

        @Override // androidx.profileinstaller.c.InterfaceC0054c
        public final void b(int i10, Object obj) {
        }
    }
}
