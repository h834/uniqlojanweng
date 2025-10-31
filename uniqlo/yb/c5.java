package yb;

import android.os.Looper;
import com.google.android.gms.internal.measurement.zzdh;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class c5 extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public zzdh f36864d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f36865e;

    /* renamed from: f, reason: collision with root package name */
    public final h5 f36866f;

    /* renamed from: i, reason: collision with root package name */
    public final g5 f36867i;

    /* renamed from: p, reason: collision with root package name */
    public final n6.s f36868p;

    public c5(d2 d2Var) {
        super(d2Var);
        this.f36865e = true;
        this.f36866f = new h5(this);
        this.f36867i = new g5(this);
        this.f36868p = new n6.s(this);
    }

    @Override // yb.h1
    public final boolean r() {
        return false;
    }

    public final void s() {
        i();
        if (this.f36864d == null) {
            this.f36864d = new zzdh(Looper.getMainLooper());
        }
    }
}
