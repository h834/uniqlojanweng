package r6;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.net.URL;
import java.security.MessageDigest;

/* compiled from: GlideUrl.java */
/* loaded from: classes.dex */
public final class g implements k6.e {

    /* renamed from: b, reason: collision with root package name */
    public final h f29056b;

    /* renamed from: c, reason: collision with root package name */
    public final URL f29057c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29058d;

    /* renamed from: e, reason: collision with root package name */
    public String f29059e;

    /* renamed from: f, reason: collision with root package name */
    public URL f29060f;

    /* renamed from: g, reason: collision with root package name */
    public volatile byte[] f29061g;
    public int h;

    public g(URL url) {
        j jVar = h.f29062a;
        h7.j.b(url);
        this.f29057c = url;
        this.f29058d = null;
        h7.j.b(jVar);
        this.f29056b = jVar;
    }

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        if (this.f29061g == null) {
            this.f29061g = c().getBytes(k6.e.f20601a);
        }
        messageDigest.update(this.f29061g);
    }

    public final String c() {
        String str = this.f29058d;
        if (str == null) {
            URL url = this.f29057c;
            h7.j.b(url);
            return url.toString();
        }
        return str;
    }

    public final URL d() {
        if (this.f29060f == null) {
            if (TextUtils.isEmpty(this.f29059e)) {
                String str = this.f29058d;
                if (TextUtils.isEmpty(str)) {
                    URL url = this.f29057c;
                    h7.j.b(url);
                    str = url.toString();
                }
                this.f29059e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
            }
            this.f29060f = new URL(this.f29059e);
        }
        return this.f29060f;
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (!c().equals(gVar.c()) || !this.f29056b.equals(gVar.f29056b)) {
            return false;
        }
        return true;
    }

    @Override // k6.e
    public final int hashCode() {
        if (this.h == 0) {
            int hashCode = c().hashCode();
            this.h = hashCode;
            this.h = this.f29056b.hashCode() + (hashCode * 31);
        }
        return this.h;
    }

    public final String toString() {
        return c();
    }

    public g(String str) {
        this(str, h.f29062a);
    }

    public g(String str, j jVar) {
        this.f29057c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f29058d = str;
            h7.j.b(jVar);
            this.f29056b = jVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
