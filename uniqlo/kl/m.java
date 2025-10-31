package kl;

import an.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MessageListViewModel.kt */
/* loaded from: classes2.dex */
public final class m extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f21459a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(g gVar) {
        super(1);
        this.f21459a = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        Boolean hasUnreadMessage = bool;
        Intrinsics.checkNotNullParameter(hasUnreadMessage, "hasUnreadMessage");
        boolean booleanValue = hasUnreadMessage.booleanValue();
        g gVar = this.f21459a;
        if (booleanValue) {
            gVar.f21445p.y1(null);
        } else {
            gVar.u.c(o1.f1589a);
        }
        return Unit.f21786a;
    }
}
