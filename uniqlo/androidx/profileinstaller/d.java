package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import x.e;

/* compiled from: ProfileVerifier.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final e<c> f5429a = new e<>();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f5430b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static c f5431c = null;

    /* compiled from: ProfileVerifier.java */
    /* loaded from: classes.dex */
    public static class a {
        public static PackageInfo a(PackageManager packageManager, Context context) {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* compiled from: ProfileVerifier.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f5432a;

        /* renamed from: b, reason: collision with root package name */
        public final int f5433b;

        /* renamed from: c, reason: collision with root package name */
        public final long f5434c;

        /* renamed from: d, reason: collision with root package name */
        public final long f5435d;

        public b(long j10, int i10, int i11, long j11) {
            this.f5432a = i10;
            this.f5433b = i11;
            this.f5434c = j10;
            this.f5435d = j11;
        }

        public static b a(@NonNull File file) {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readLong(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } catch (Throwable th2) {
                try {
                    dataInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public final void b(@NonNull File file) {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f5432a);
                dataOutputStream.writeInt(this.f5433b);
                dataOutputStream.writeLong(this.f5434c);
                dataOutputStream.writeLong(this.f5435d);
                dataOutputStream.close();
            } catch (Throwable th2) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f5433b == bVar.f5433b && this.f5434c == bVar.f5434c && this.f5432a == bVar.f5432a && this.f5435d == bVar.f5435d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.f5433b), Long.valueOf(this.f5434c), Integer.valueOf(this.f5432a), Long.valueOf(this.f5435d));
        }
    }

    /* compiled from: ProfileVerifier.java */
    /* loaded from: classes.dex */
    public static class c {
    }

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            return a.a(packageManager, context).lastUpdateTime;
        }
        return packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static c b(int i10, boolean z10, boolean z11) {
        c cVar = new c();
        f5431c = cVar;
        f5429a.o(cVar);
        return f5431c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:14|(1:78)(1:18)|19|(1:77)(1:23)|24|25|26|(2:63|64)(1:28)|29|(8:36|(1:40)|(1:47)|48|(2:55|56)|52|53|54)|(1:62)|(1:40)|(3:42|45|47)|48|(1:50)|55|56|52|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00cc, code lost:
    
        r3 = 196608;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x009d, code lost:
    
        r3 = 1;
     */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(@NonNull Context context, boolean z10) {
        boolean z11;
        boolean z12;
        b a10;
        b bVar;
        int i10;
        if (!z10 && f5431c != null) {
            return;
        }
        synchronized (f5430b) {
            if (!z10) {
                if (f5431c != null) {
                    return;
                }
            }
            int i11 = 0;
            if (Build.VERSION.SDK_INT == 30) {
                b(262144, false, false);
                return;
            }
            File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
            long length = file.length();
            if (file.exists() && length > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
            long length2 = file2.length();
            if (file2.exists() && length2 > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            try {
                long a11 = a(context);
                File file3 = new File(context.getFilesDir(), "profileInstalled");
                if (file3.exists()) {
                    try {
                        a10 = b.a(file3);
                    } catch (IOException unused) {
                        b(131072, z11, z12);
                        return;
                    }
                } else {
                    a10 = null;
                }
                if (a10 != null && a10.f5434c == a11 && (i10 = a10.f5433b) != 2) {
                    i11 = i10;
                    if (z10 && z12 && i11 != 1) {
                        i11 = 2;
                    }
                    if (a10 != null && a10.f5433b == 2 && i11 == 1 && length < a10.f5435d) {
                        i11 = 3;
                    }
                    bVar = new b(a11, 1, i11, length2);
                    if (a10 != null || !a10.equals(bVar)) {
                        bVar.b(file3);
                    }
                    b(i11, z11, z12);
                }
                if (z12) {
                    i11 = 2;
                }
                if (z10) {
                    i11 = 2;
                }
                if (a10 != null) {
                    i11 = 3;
                }
                bVar = new b(a11, 1, i11, length2);
                if (a10 != null) {
                }
                bVar.b(file3);
                b(i11, z11, z12);
            } catch (PackageManager.NameNotFoundException unused2) {
                b(65536, z11, z12);
            }
        }
    }
}
