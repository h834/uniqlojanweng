package xi;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wi.a;

/* compiled from: UniqueTabHistoryController.kt */
/* loaded from: classes2.dex */
public final class f extends b {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet<Integer> f35747c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull a.C0500a fragNavPopController, @NotNull wi.c fragNavSwitchController) {
        super(fragNavPopController, fragNavSwitchController);
        Intrinsics.checkNotNullParameter(fragNavPopController, "fragNavPopController");
        Intrinsics.checkNotNullParameter(fragNavSwitchController, "fragNavSwitchController");
        this.f35747c = new LinkedHashSet<>();
    }

    @Override // xi.e
    public final void a(int i10) {
        LinkedHashSet<Integer> linkedHashSet = this.f35747c;
        linkedHashSet.remove(Integer.valueOf(i10));
        linkedHashSet.add(Integer.valueOf(i10));
    }

    @Override // xi.b
    public final int e() {
        ArrayList<Integer> g4 = g();
        LinkedHashSet<Integer> linkedHashSet = this.f35747c;
        Integer num = g4.get(linkedHashSet.size() - 1);
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        int intValue = num.intValue();
        Integer num2 = g4.get(linkedHashSet.size() - 2);
        Intrinsics.checkNotNullExpressionValue(num2, "get(...)");
        int intValue2 = num2.intValue();
        linkedHashSet.remove(Integer.valueOf(intValue));
        linkedHashSet.remove(Integer.valueOf(intValue2));
        return intValue2;
    }

    @Override // xi.b
    public final int f() {
        return this.f35747c.size();
    }

    @Override // xi.b
    @NotNull
    public final ArrayList<Integer> g() {
        return new ArrayList<>(this.f35747c);
    }

    @Override // xi.b
    public final void h(@NotNull ArrayList<Integer> history) {
        Intrinsics.checkNotNullParameter(history, "history");
        LinkedHashSet<Integer> linkedHashSet = this.f35747c;
        linkedHashSet.clear();
        linkedHashSet.addAll(history);
    }
}
