package p6;

import androidx.annotation.NonNull;
import h7.k;
import i7.a;
import i7.d;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: SafeKeyGenerator.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final h7.g<k6.e, String> f27136a = new h7.g<>(1000);

    /* renamed from: b, reason: collision with root package name */
    public final a.c f27137b = i7.a.a(10, new a());

    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: classes.dex */
    public class a implements a.b<b> {
        @Override // i7.a.b
        public final b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* compiled from: SafeKeyGenerator.java */
    /* loaded from: classes.dex */
    public static final class b implements a.d {

        /* renamed from: a, reason: collision with root package name */
        public final MessageDigest f27138a;

        /* renamed from: b, reason: collision with root package name */
        public final d.a f27139b = new d.a();

        public b(MessageDigest messageDigest) {
            this.f27138a = messageDigest;
        }

        @Override // i7.a.d
        @NonNull
        public final d.a i() {
            return this.f27139b;
        }
    }

    public final String a(k6.e eVar) {
        Object obj;
        String str;
        String str2;
        synchronized (this.f27136a) {
            h7.g<k6.e, String> gVar = this.f27136a;
            synchronized (gVar) {
                obj = gVar.f15609a.get(eVar);
            }
            str = (String) obj;
        }
        if (str == null) {
            Object b9 = this.f27137b.b();
            h7.j.b(b9);
            b bVar = (b) b9;
            try {
                eVar.a(bVar.f27138a);
                byte[] digest = bVar.f27138a.digest();
                char[] cArr = k.f15617b;
                synchronized (cArr) {
                    for (int i10 = 0; i10 < digest.length; i10++) {
                        int i11 = digest[i10] & 255;
                        int i12 = i10 * 2;
                        char[] cArr2 = k.f15616a;
                        cArr[i12] = cArr2[i11 >>> 4];
                        cArr[i12 + 1] = cArr2[i11 & 15];
                    }
                    str2 = new String(cArr);
                }
                this.f27137b.a(bVar);
                str = str2;
            } catch (Throwable th2) {
                this.f27137b.a(bVar);
                throw th2;
            }
        }
        synchronized (this.f27136a) {
            this.f27136a.c(eVar, str);
        }
        return str;
    }
}
