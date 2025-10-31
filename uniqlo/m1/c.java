package m1;

import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import ms.j;

/* compiled from: PreferenceDataStoreFactory.kt */
/* loaded from: classes.dex */
public final class c extends j implements Function0<File> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0<File> f23041a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l1.b bVar) {
        super(0);
        this.f23041a = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final File invoke() {
        File invoke = this.f23041a.invoke();
        Intrinsics.checkNotNullParameter(invoke, "<this>");
        String name = invoke.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (Intrinsics.a(r.P(name, ""), "preferences_pb")) {
            return invoke;
        }
        throw new IllegalStateException(("File extension for file: " + invoke + " does not match required extension for Preferences file: preferences_pb").toString());
    }
}
