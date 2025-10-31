package kotlin.text;

import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import us.q;
import zr.z;

/* compiled from: Regex.kt */
/* loaded from: classes2.dex */
public final class c implements MatchResult {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Matcher f21835a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f21836b;

    /* compiled from: Regex.kt */
    /* loaded from: classes2.dex */
    public static final class a extends zr.a<MatchGroup> {

        /* compiled from: Regex.kt */
        @Metadata
        /* renamed from: kotlin.text.c$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0280a extends ms.j implements Function1<Integer, MatchGroup> {
            public C0280a() {
                super(1);
            }

            public final MatchGroup b(int i10) {
                return a.this.h(i10);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ MatchGroup invoke(Integer num) {
                return b(num.intValue());
            }
        }

        public a() {
        }

        @Override // zr.a
        public final int a() {
            return c.this.f21835a.groupCount() + 1;
        }

        @Override // zr.a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            boolean z10;
            if (obj == null) {
                z10 = true;
            } else {
                z10 = obj instanceof MatchGroup;
            }
            if (!z10) {
                return false;
            }
            return super.contains((MatchGroup) obj);
        }

        public final MatchGroup h(int i10) {
            c cVar = c.this;
            Matcher matcher = cVar.f21835a;
            IntRange c10 = kotlin.ranges.f.c(matcher.start(i10), matcher.end(i10));
            if (Integer.valueOf(c10.f21807a).intValue() >= 0) {
                String group = cVar.f21835a.group(i10);
                Intrinsics.checkNotNullExpressionValue(group, "group(...)");
                return new MatchGroup(group, c10);
            }
            return null;
        }

        @Override // zr.a, java.util.Collection
        public final boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        @NotNull
        public final Iterator<MatchGroup> iterator() {
            Intrinsics.checkNotNullParameter(this, "<this>");
            return new q.a(us.p.c(z.o(new IntRange(0, a() - 1)), new C0280a()));
        }
    }

    public c(@NotNull Matcher matcher, @NotNull CharSequence input) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        Intrinsics.checkNotNullParameter(input, "input");
        this.f21835a = matcher;
        this.f21836b = new a();
    }
}
