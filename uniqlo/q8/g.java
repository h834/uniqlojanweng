package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28204a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f28205b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28206c = true;

    public /* synthetic */ g(o oVar, int i10) {
        this.f28204a = i10;
        this.f28205b = oVar;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28204a;
        boolean z10 = this.f28206c;
        o this$0 = this.f28205b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28243a.M(z10);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28243a.D(z10);
                this$0.f28244b.c(Boolean.valueOf(z10));
                return;
        }
    }
}
