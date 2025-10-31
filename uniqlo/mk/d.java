package mk;

import kotlin.jvm.internal.Intrinsics;
import wl.e0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23241a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f23242b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f23243c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gk.a f23244d;

    public /* synthetic */ d(gk.a aVar, String str, String str2, int i10) {
        this.f23241a = i10;
        this.f23244d = aVar;
        this.f23242b = str;
        this.f23243c = str2;
    }

    @Override // yq.a
    public final void run() {
        boolean z10;
        int i10 = this.f23241a;
        String productName = this.f23243c;
        String productId = this.f23242b;
        gk.a aVar = this.f23244d;
        switch (i10) {
            case 0:
                e this$0 = (e) aVar;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(productId, "$productId");
                Intrinsics.checkNotNullParameter(productName, "$productName");
                this$0.f23247j.l(productId, productName);
                return;
            case 1:
                cl.b this$02 = (cl.b) aVar;
                Intrinsics.checkNotNullParameter(productId, "$locationHeaderUrl");
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(productName, "$redirectUrl");
                if (productId.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    this$02.f7489y.c(productName);
                    return;
                } else {
                    this$02.f7490z.c(productId);
                    return;
                }
            default:
                e0 this$03 = (e0) aVar;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(productId, "$productId");
                Intrinsics.checkNotNullParameter(productName, "$productName");
                this$03.f34414r.l(productId, productName);
                return;
        }
    }

    public /* synthetic */ d(String str, cl.b bVar, String str2) {
        this.f23241a = 1;
        this.f23242b = str;
        this.f23244d = bVar;
        this.f23243c = str2;
    }
}
