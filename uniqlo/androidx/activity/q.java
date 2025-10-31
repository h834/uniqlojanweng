package androidx.activity;

import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnBackPressedDispatcher.kt */
/* loaded from: classes.dex */
public final class q extends ms.j implements Function1<c, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f2057a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(w wVar) {
        super(1);
        this.f2057a = wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(c cVar) {
        p pVar;
        c backEvent = cVar;
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        w wVar = this.f2057a;
        zr.h<p> hVar = wVar.f2066c;
        ListIterator<p> listIterator = hVar.listIterator(hVar.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                pVar = listIterator.previous();
                if (pVar.f2054a) {
                    break;
                }
            } else {
                pVar = null;
                break;
            }
        }
        p pVar2 = pVar;
        wVar.f2067d = pVar2;
        if (pVar2 != null) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        }
        return Unit.f21786a;
    }
}
