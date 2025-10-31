package j1;

import java.io.File;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleProcessDataStore.kt */
/* loaded from: classes.dex */
public final class v extends ms.j implements Function0<File> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p<Object> f17649a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(p<Object> pVar) {
        super(0);
        this.f17649a = pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final File invoke() {
        File invoke = this.f17649a.f17582a.invoke();
        String it = invoke.getAbsolutePath();
        synchronized (p.f17581l) {
            LinkedHashSet linkedHashSet = p.f17580k;
            if (!linkedHashSet.contains(it)) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                linkedHashSet.add(it);
            } else {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + invoke + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
        }
        return invoke;
    }
}
