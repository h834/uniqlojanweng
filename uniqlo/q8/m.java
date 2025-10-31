package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28234a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f28235b;

    public /* synthetic */ m(o oVar, int i10) {
        this.f28234a = i10;
        this.f28235b = oVar;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28234a;
        o this$0 = this.f28235b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28243a.o("");
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28243a.h("");
                return;
        }
    }
}
