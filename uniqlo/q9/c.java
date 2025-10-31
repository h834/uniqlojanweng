package q9;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import ms.j;

/* compiled from: DPayRegistrationWebFragment.kt */
/* loaded from: classes.dex */
public final class c extends j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f28293a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar) {
        super(0);
        this.f28293a = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f28293a.f0().onBackPressed();
        return Unit.f21786a;
    }
}
