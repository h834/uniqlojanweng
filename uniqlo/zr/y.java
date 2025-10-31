package zr;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Collections.kt */
@Metadata
/* loaded from: classes2.dex */
final class y extends ms.j implements Function0<Iterator<Object>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterable<Object> f39268a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Iterable<Object> iterable) {
        super(0);
        this.f39268a = iterable;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Iterator<Object> invoke() {
        return this.f39268a.iterator();
    }
}
