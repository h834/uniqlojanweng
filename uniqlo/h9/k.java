package h9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15671a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q f15672b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f15673c;

    public /* synthetic */ k(q qVar) {
        this.f15671a = 1;
        this.f15672b = qVar;
        this.f15673c = false;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f15671a;
        boolean z10 = this.f15673c;
        q this$0 = this.f15672b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                vt.a.f33658a.a("****** registerDeviceId : complete ", new Object[0]);
                if (!z10) {
                    this$0.L.c(y9.g.f36739a);
                }
                this$0.D = false;
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                q8.r rVar = this$0.f15701l;
                if (rVar != null) {
                    rVar.D(z10);
                    return;
                } else {
                    Intrinsics.k("accountPreferences");
                    throw null;
                }
        }
    }

    public /* synthetic */ k(boolean z10, q qVar) {
        this.f15671a = 0;
        this.f15673c = z10;
        this.f15672b = qVar;
    }
}
