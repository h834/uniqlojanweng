package ze;

import android.util.Log;
import com.facebook.stetho.common.Utf8Charset;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;
import ze.h;

/* compiled from: QueueFileLogStore.java */
/* loaded from: classes2.dex */
public final class i implements c {

    /* renamed from: d, reason: collision with root package name */
    public static final Charset f38347d = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a, reason: collision with root package name */
    public final File f38348a;

    /* renamed from: b, reason: collision with root package name */
    public final int f38349b = 65536;

    /* renamed from: c, reason: collision with root package name */
    public h f38350c;

    /* compiled from: QueueFileLogStore.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final byte[] f38351a;

        /* renamed from: b, reason: collision with root package name */
        public final int f38352b;

        public a(byte[] bArr, int i10) {
            this.f38351a = bArr;
            this.f38352b = i10;
        }
    }

    public i(File file) {
        this.f38348a = file;
    }

    @Override // ze.c
    public final void a() {
        xe.g.b(this.f38350c, "There was a problem closing the Crashlytics log file.");
        this.f38350c = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    @Override // ze.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b() {
        a aVar;
        byte[] bArr;
        if (this.f38348a.exists()) {
            d();
            h hVar = this.f38350c;
            if (hVar != null) {
                int[] iArr = {0};
                byte[] bArr2 = new byte[hVar.i0()];
                try {
                    h hVar2 = this.f38350c;
                    synchronized (hVar2) {
                        int i10 = hVar2.f38338d.f38342a;
                        for (int i11 = 0; i11 < hVar2.f38337c; i11++) {
                            h.a C = hVar2.C(i10);
                            h.b bVar = new h.b(C);
                            int i12 = C.f38343b;
                            try {
                                bVar.read(bArr2, iArr[0], i12);
                                iArr[0] = iArr[0] + i12;
                                bVar.close();
                                i10 = hVar2.m0(C.f38342a + 4 + C.f38343b);
                            } catch (Throwable th2) {
                                bVar.close();
                                throw th2;
                            }
                        }
                    }
                } catch (IOException e10) {
                    Log.e("FirebaseCrashlytics", "A problem occurred while reading the Crashlytics log file.", e10);
                }
                aVar = new a(bArr2, iArr[0]);
                if (aVar != null) {
                    bArr = null;
                } else {
                    int i13 = aVar.f38352b;
                    bArr = new byte[i13];
                    System.arraycopy(aVar.f38351a, 0, bArr, 0, i13);
                }
                if (bArr != null) {
                    return null;
                }
                return new String(bArr, f38347d);
            }
        }
        aVar = null;
        if (aVar != null) {
        }
        if (bArr != null) {
        }
    }

    @Override // ze.c
    public final void c(long j10, String str) {
        boolean z10;
        d();
        int i10 = this.f38349b;
        if (this.f38350c != null) {
            if (str == null) {
                str = "null";
            }
            try {
                int i11 = i10 / 4;
                if (str.length() > i11) {
                    str = "..." + str.substring(str.length() - i11);
                }
                this.f38350c.a(String.format(Locale.US, "%d %s%n", Long.valueOf(j10), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f38347d));
                while (true) {
                    h hVar = this.f38350c;
                    synchronized (hVar) {
                        if (hVar.f38337c == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    if (!z10 && this.f38350c.i0() > i10) {
                        this.f38350c.d0();
                    } else {
                        return;
                    }
                }
            } catch (IOException e10) {
                Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e10);
            }
        }
    }

    public final void d() {
        File file = this.f38348a;
        if (this.f38350c == null) {
            try {
                this.f38350c = new h(file);
            } catch (IOException e10) {
                Log.e("FirebaseCrashlytics", "Could not open log file: " + file, e10);
            }
        }
    }
}
