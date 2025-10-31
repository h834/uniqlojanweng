package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28207a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28208b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28209c;

    public /* synthetic */ g0(Object obj, int i10, int i11) {
        this.f28207a = i11;
        this.f28209c = obj;
        this.f28208b = i10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28207a;
        int i11 = this.f28208b;
        Object obj = this.f28209c;
        switch (i10) {
            case 0:
                t0 this$0 = (t0) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.g0(i11);
                return;
            default:
                r8.n this$02 = (r8.n) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.f29302p.edit().putInt("product_gender", i11).apply();
                return;
        }
    }
}
