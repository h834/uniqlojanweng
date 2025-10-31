package r8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductStyleHintResult;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductStylesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class m1<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z1<Object, Object, Object> f29277a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29278b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29279c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f29280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f29281e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f29282f;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f29283i;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f29284p;

    public m1(z1<Object, Object, Object> z1Var, String str, String str2, Integer num, Integer num2, String str3, String str4, String str5) {
        this.f29277a = z1Var;
        this.f29278b = str;
        this.f29279c = str2;
        this.f29280d = num;
        this.f29281e = num2;
        this.f29282f = str3;
        this.f29283i = str4;
        this.f29284p = str5;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        int i10;
        Integer d5;
        Integer d10;
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProductStyleHintResult productStyleHintResult = (ProductStyleHintResult) it.getResult();
        if (productStyleHintResult != null) {
            String str = this.f29279c;
            Integer num = this.f29280d;
            Integer num2 = this.f29281e;
            String str2 = this.f29282f;
            String str3 = this.f29283i;
            String str4 = this.f29284p;
            z1<Object, Object, Object> z1Var = this.f29277a;
            tr.a<Pair<String, Object>> aVar = z1Var.f29488g;
            Object a10 = z1Var.f29484c.a(productStyleHintResult);
            String str5 = this.f29278b;
            aVar.c(new Pair<>(str5, a10));
            w7.z pagination = productStyleHintResult.getPagination();
            int i11 = 0;
            if (pagination != null && (d10 = pagination.d()) != null) {
                i10 = d10.intValue();
            } else {
                i10 = 0;
            }
            z1Var.f29489i.c(new Pair<>(str5, Integer.valueOf(i10)));
            z1Var.f29491k.c(z1.n(str, str2, str3, str4, num, num2));
            w7.z pagination2 = productStyleHintResult.getPagination();
            if (pagination2 != null && (d5 = pagination2.d()) != null) {
                i11 = d5.intValue();
            }
            z1Var.f29490j.c(new Pair<>(str5, Integer.valueOf(i11)));
        }
    }
}
