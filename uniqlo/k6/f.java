package k6;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: Option.java */
/* loaded from: classes.dex */
public final class f<T> {

    /* renamed from: e, reason: collision with root package name */
    public static final a f20602e = new a();

    /* renamed from: a, reason: collision with root package name */
    public final T f20603a;

    /* renamed from: b, reason: collision with root package name */
    public final b<T> f20604b;

    /* renamed from: c, reason: collision with root package name */
    public final String f20605c;

    /* renamed from: d, reason: collision with root package name */
    public volatile byte[] f20606d;

    /* compiled from: Option.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(@NonNull byte[] bArr, @NonNull T t7, @NonNull MessageDigest messageDigest);
    }

    public f(@NonNull String str, T t7, @NonNull b<T> bVar) {
        if (!TextUtils.isEmpty(str)) {
            this.f20605c = str;
            this.f20603a = t7;
            this.f20604b = bVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    @NonNull
    public static f a(@NonNull Object obj, @NonNull String str) {
        return new f(str, obj, f20602e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f20605c.equals(((f) obj).f20605c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20605c.hashCode();
    }

    public final String toString() {
        return a0.a.n(new StringBuilder("Option{key='"), this.f20605c, "'}");
    }

    /* compiled from: Option.java */
    /* loaded from: classes.dex */
    public class a implements b<Object> {
        @Override // k6.f.b
        public final void a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }
}
