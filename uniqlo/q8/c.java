package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28182a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f28183b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28184c;

    public /* synthetic */ c(o oVar, boolean z10) {
        this.f28184c = oVar;
        this.f28183b = z10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28182a;
        boolean z10 = this.f28183b;
        Object obj = this.f28184c;
        switch (i10) {
            case 0:
                o this$0 = (o) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28243a.r(z10);
                return;
            default:
                h9.q this$02 = (h9.q) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                vt.a.f33658a.a("[PaymentDataManager] putSmsAuthCompleted = " + z10, new Object[0]);
                tr.a<Boolean> aVar = this$02.f15709t;
                if (aVar != null) {
                    aVar.c(Boolean.valueOf(z10));
                    return;
                } else {
                    Intrinsics.k("smsAuthSubject");
                    throw null;
                }
        }
    }

    public /* synthetic */ c(boolean z10, h9.q qVar) {
        this.f28183b = z10;
        this.f28184c = qVar;
    }
}
