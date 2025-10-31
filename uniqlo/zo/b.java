package zo;

import gk.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListFilterBottomSheetDialog.kt */
/* loaded from: classes2.dex */
public final class b extends ms.j implements Function1<z, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public static final b f39184a = new b();

    public b() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(z zVar) {
        z it = zVar;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getRawValue());
    }
}
