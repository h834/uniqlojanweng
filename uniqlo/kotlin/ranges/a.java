package kotlin.ranges;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: Progressions.kt */
@Metadata
/* loaded from: classes2.dex */
public class a implements Iterable<Character>, ns.a {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C0279a f21801d = new C0279a(null);

    /* renamed from: a, reason: collision with root package name */
    public final char f21802a;

    /* renamed from: b, reason: collision with root package name */
    public final char f21803b;

    /* renamed from: c, reason: collision with root package name */
    public final int f21804c = 1;

    /* compiled from: Progressions.kt */
    @Metadata
    /* renamed from: kotlin.ranges.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0279a {
        public C0279a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a(char c10, char c11) {
        this.f21802a = c10;
        this.f21803b = (char) fe.b.m(c10, c11, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator<Character> iterator() {
        return new ss.a(this.f21802a, this.f21803b, this.f21804c);
    }
}
