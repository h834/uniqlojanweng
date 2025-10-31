package e8;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: InventoryDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class e extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b<Object, Object> f12587a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12588b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12589c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f12591e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<String> f12592f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f12593i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f12594p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b<Object, Object> bVar, String str, String str2, String str3, String str4, List<String> list, String str5, boolean z10) {
        super(0);
        this.f12587a = bVar;
        this.f12588b = str;
        this.f12589c = str2;
        this.f12590d = str3;
        this.f12591e = str4;
        this.f12592f = list;
        this.f12593i = str5;
        this.f12594p = z10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f12587a.c(this.f12588b, this.f12589c, this.f12590d, this.f12591e, this.f12593i, this.f12592f, this.f12594p);
    }
}
