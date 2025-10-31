package kotlin.text;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Strings.kt */
@Metadata
/* loaded from: classes2.dex */
public final class o extends ms.j implements Function2<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ char[] f21842a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21843b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(char[] cArr, boolean z10) {
        super(2);
        this.f21842a = cArr;
        this.f21843b = z10;
    }

    public final Pair<Integer, Integer> b(@NotNull CharSequence $receiver, int i10) {
        Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
        int y10 = r.y(i10, $receiver, this.f21843b, this.f21842a);
        if (y10 < 0) {
            return null;
        }
        return new Pair<>(Integer.valueOf(y10), 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(CharSequence charSequence, Integer num) {
        return b(charSequence, num.intValue());
    }
}
