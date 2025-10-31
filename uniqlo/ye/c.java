package ye;

import kotlin.jvm.functions.Function0;
import ms.j;
import ye.f;

/* compiled from: CrashlyticsWorkers.kt */
/* loaded from: classes2.dex */
public final class c extends j implements Function0<String> {

    /* renamed from: a, reason: collision with root package name */
    public static final c f37509a = new c();

    public c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb2 = new StringBuilder("Must be called on a background thread, was called on ");
        f.f37512d.getClass();
        sb2.append(f.a.a());
        sb2.append('.');
        return sb2.toString();
    }
}
