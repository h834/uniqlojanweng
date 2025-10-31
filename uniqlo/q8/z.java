package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class z implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28279a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28280b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28281c;

    public /* synthetic */ z(t0 t0Var, boolean z10, int i10) {
        this.f28279a = i10;
        this.f28280b = t0Var;
        this.f28281c = z10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28279a;
        boolean z10 = this.f28281c;
        t0 this$0 = this.f28280b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.k(z10);
                return;
            case 1:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.v0(z10);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.D(z10);
                return;
        }
    }
}
