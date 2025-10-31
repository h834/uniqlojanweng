package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28214a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f28215b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f28216c;

    public /* synthetic */ i(o oVar, String str, int i10) {
        this.f28214a = i10;
        this.f28215b = oVar;
        this.f28216c = str;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28214a;
        String basketId = this.f28216c;
        o this$0 = this.f28215b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(basketId, "$email");
                this$0.f28243a.o(basketId);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(basketId, "$basketId");
                this$0.f28243a.g(basketId);
                return;
        }
    }
}
