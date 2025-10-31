package ko;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RankingListTabFragment.kt */
/* loaded from: classes2.dex */
public final class g0 extends ms.j implements Function1<String, CharSequence> {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f21578a = new g0();

    public g0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(String str) {
        boolean z10;
        String it = str;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            char upperCase = Character.toUpperCase(it.charAt(0));
            String substring = it.substring(1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            return upperCase + substring;
        }
        return it;
    }
}
