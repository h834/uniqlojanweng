package androidx.activity;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: OnBackPressedDispatcher.kt */
/* loaded from: classes.dex */
public final class s extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f2059a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(w wVar) {
        super(0);
        this.f2059a = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f2059a.b();
        return Unit.f21786a;
    }
}
