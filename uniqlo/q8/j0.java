package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28222a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28223b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f28224c;

    public /* synthetic */ j0(t0 t0Var, String str, int i10) {
        this.f28222a = i10;
        this.f28223b = t0Var;
        this.f28224c = str;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28222a;
        String id2 = this.f28224c;
        t0 this$0 = this.f28223b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(id2, "$selectedData");
                this$0.f28267a.G(id2);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(id2, "$id");
                this$0.f28267a.h0(id2);
                return;
        }
    }
}
