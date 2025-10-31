package yb;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import ra.a;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class z4 extends o5 {

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f37470e;

    /* renamed from: f, reason: collision with root package name */
    public final j1 f37471f;

    /* renamed from: i, reason: collision with root package name */
    public final j1 f37472i;

    /* renamed from: p, reason: collision with root package name */
    public final j1 f37473p;

    /* renamed from: q, reason: collision with root package name */
    public final j1 f37474q;

    /* renamed from: r, reason: collision with root package name */
    public final j1 f37475r;

    /* renamed from: s, reason: collision with root package name */
    public final j1 f37476s;

    public z4(s5 s5Var) {
        super(s5Var);
        this.f37470e = new HashMap();
        this.f37471f = new j1(g(), "last_delete_stale", 0L);
        this.f37472i = new j1(g(), "last_delete_stale_batch", 0L);
        this.f37473p = new j1(g(), "backoff", 0L);
        this.f37474q = new j1(g(), "last_upload", 0L);
        this.f37475r = new j1(g(), "last_upload_attempt", 0L);
        this.f37476s = new j1(g(), "midnight_offset", 0L);
    }

    @Override // yb.o5
    public final boolean o() {
        return false;
    }

    @Deprecated
    public final Pair<String, Boolean> p(String str) {
        y4 y4Var;
        a.C0408a c0408a;
        i();
        ((mp.t) zzb()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.f37470e;
        y4 y4Var2 = (y4) hashMap.get(str);
        if (y4Var2 != null && elapsedRealtime < y4Var2.f37454c) {
            return new Pair<>(y4Var2.f37452a, Boolean.valueOf(y4Var2.f37453b));
        }
        e e10 = e();
        e10.getClass();
        long q10 = e10.q(str, b0.f36781b) + elapsedRealtime;
        try {
            try {
                c0408a = ra.a.a(zza());
            } catch (PackageManager.NameNotFoundException unused) {
                if (y4Var2 != null && elapsedRealtime < y4Var2.f37454c + e().q(str, b0.f36784c)) {
                    return new Pair<>(y4Var2.f37452a, Boolean.valueOf(y4Var2.f37453b));
                }
                c0408a = null;
            }
        } catch (Exception e11) {
            zzj().f37410v.b("Unable to get advertising id", e11);
            y4Var = new y4("", q10, false);
        }
        if (c0408a == null) {
            return new Pair<>("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
        }
        String str2 = c0408a.f29601a;
        boolean z10 = c0408a.f29602b;
        if (str2 != null) {
            y4Var = new y4(str2, q10, z10);
        } else {
            y4Var = new y4("", q10, z10);
        }
        hashMap.put(str, y4Var);
        return new Pair<>(y4Var.f37452a, Boolean.valueOf(y4Var.f37453b));
    }

    @Deprecated
    public final String q(String str, boolean z10) {
        String str2;
        i();
        if (z10) {
            str2 = (String) p(str).first;
        } else {
            str2 = "00000000-0000-0000-0000-000000000000";
        }
        MessageDigest y02 = e6.y0();
        if (y02 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, y02.digest(str2.getBytes())));
    }
}
