package qo;

import am.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterTaxonomySectionCell.kt */
/* loaded from: classes2.dex */
public final class d1 extends ms.j implements Function1<e.h, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Integer f28650a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(Integer num) {
        super(1);
        this.f28650a = num;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(e.h hVar) {
        boolean z10;
        e.h it = hVar;
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = it.f1256a;
        Integer num = this.f28650a;
        if (num != null && i10 == num.intValue()) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
