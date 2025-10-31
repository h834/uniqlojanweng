package androidx.activity;

import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: OnBackPressedDispatcher.kt */
/* loaded from: classes.dex */
public final class t extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f2060a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar) {
        super(0);
        this.f2060a = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        p pVar;
        w wVar = this.f2060a;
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
        wVar.f2067d = null;
        return Unit.f21786a;
    }
}
