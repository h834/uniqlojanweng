package yb;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class b1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final c1 f36837a;

    /* renamed from: b, reason: collision with root package name */
    public final int f36838b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f36839c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f36840d;

    /* renamed from: e, reason: collision with root package name */
    public final String f36841e;

    /* renamed from: f, reason: collision with root package name */
    public final Map<String, List<String>> f36842f;

    public b1(String str, c1 c1Var, int i10, IOException iOException, byte[] bArr, Map map) {
        com.google.android.gms.common.internal.r.j(c1Var);
        this.f36837a = c1Var;
        this.f36838b = i10;
        this.f36839c = iOException;
        this.f36840d = bArr;
        this.f36841e = str;
        this.f36842f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f36837a.c(this.f36841e, this.f36838b, this.f36839c, this.f36840d, this.f36842f);
    }
}
