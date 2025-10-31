package r9;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: SMSAuthFragment.kt */
/* loaded from: classes.dex */
public final class t extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f29576a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(s sVar) {
        super(0);
        this.f29576a = sVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        int i10;
        s sVar = this.f29576a;
        ArrayList<androidx.fragment.app.a> arrayList = sVar.t().f3421d;
        if (arrayList != null) {
            i10 = arrayList.size();
        } else {
            i10 = 0;
        }
        if (i10 == 0) {
            sVar.f0().finish();
        } else {
            sVar.t().P();
        }
        return Unit.f21786a;
    }
}
