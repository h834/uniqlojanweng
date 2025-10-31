package yj;

import an.o1;
import kotlin.jvm.internal.Intrinsics;
import wl.e0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37555a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f37556b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f37557c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f37558d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f37559e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f37560f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ gk.a f37561g;

    public /* synthetic */ d(gk.a aVar, String str, int i10, String str2, String str3, float f10, int i11) {
        this.f37555a = i11;
        this.f37561g = aVar;
        this.f37556b = str;
        this.f37557c = i10;
        this.f37558d = str2;
        this.f37559e = str3;
        this.f37560f = f10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f37555a;
        gk.a aVar = this.f37561g;
        switch (i10) {
            case 0:
                h this$0 = (h) aVar;
                String currency = this.f37556b;
                int i11 = this.f37557c;
                String productName = this.f37558d;
                String productId = this.f37559e;
                float f10 = this.f37560f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(currency, "$currency");
                Intrinsics.checkNotNullParameter(productName, "$productName");
                Intrinsics.checkNotNullParameter(productId, "$productId");
                this$0.f37578j.f(currency, i11, productName, productId, f10);
                this$0.f37579k.c(o1.f1589a);
                return;
            default:
                e0 this$02 = (e0) aVar;
                String currency2 = this.f37556b;
                int i12 = this.f37557c;
                String productName2 = this.f37558d;
                String productId2 = this.f37559e;
                float f11 = this.f37560f;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(currency2, "$currency");
                Intrinsics.checkNotNullParameter(productName2, "$productName");
                Intrinsics.checkNotNullParameter(productId2, "$productId");
                this$02.f34414r.f(currency2, i12, productName2, productId2, f11);
                this$02.J.c(o1.f1589a);
                return;
        }
    }
}
