package kotlin.text;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Strings.kt */
@Metadata
/* loaded from: classes2.dex */
public final class p extends ms.j implements Function2<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<String> f21844a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21845b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(List<String> list, boolean z10) {
        super(2);
        this.f21844a = list;
        this.f21845b = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Integer, Integer> b(@NotNull CharSequence $receiver, int i10) {
        Object obj;
        Pair pair;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter($receiver, "$this$$receiver");
        List<String> list = this.f21844a;
        boolean z10 = this.f21845b;
        if (!z10 && list.size() == 1) {
            List<String> list2 = list;
            Intrinsics.checkNotNullParameter(list2, "<this>");
            if (list2 instanceof List) {
                List<String> list3 = list2;
                Intrinsics.checkNotNullParameter(list3, "<this>");
                int size = list3.size();
                if (size != 0) {
                    if (size == 1) {
                        obj3 = list3.get(0);
                    } else {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                } else {
                    throw new NoSuchElementException("List is empty.");
                }
            } else {
                Iterator<T> it = list2.iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    if (!it.hasNext()) {
                        obj3 = next;
                    } else {
                        throw new IllegalArgumentException("Collection has more than one element.");
                    }
                } else {
                    throw new NoSuchElementException("Collection is empty.");
                }
            }
            String str = (String) obj3;
            int x10 = r.x($receiver, str, i10, false, 4);
            if (x10 >= 0) {
                pair = new Pair(Integer.valueOf(x10), str);
            }
            pair = null;
        } else {
            if (i10 < 0) {
                i10 = 0;
            }
            IntRange intRange = new IntRange(i10, $receiver.length());
            boolean z11 = $receiver instanceof String;
            int i11 = intRange.f21809c;
            int i12 = intRange.f21808b;
            if (z11) {
                if ((i11 > 0 && i10 <= i12) || (i11 < 0 && i12 <= i10)) {
                    while (true) {
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj2 = it2.next();
                                String str2 = (String) obj2;
                                if (n.l(str2, 0, (String) $receiver, i10, str2.length(), z10)) {
                                    break;
                                }
                            } else {
                                obj2 = null;
                                break;
                            }
                        }
                        String str3 = (String) obj2;
                        if (str3 != null) {
                            pair = new Pair(Integer.valueOf(i10), str3);
                            break;
                        }
                        if (i10 == i12) {
                            break;
                        }
                        i10 += i11;
                    }
                }
                pair = null;
            } else {
                if ((i11 > 0 && i10 <= i12) || (i11 < 0 && i12 <= i10)) {
                    while (true) {
                        Iterator<T> it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                obj = it3.next();
                                String str4 = (String) obj;
                                if (r.F(str4, 0, $receiver, i10, str4.length(), z10)) {
                                    break;
                                }
                            } else {
                                obj = null;
                                break;
                            }
                        }
                        String str5 = (String) obj;
                        if (str5 != null) {
                            pair = new Pair(Integer.valueOf(i10), str5);
                            break;
                        }
                        if (i10 == i12) {
                            break;
                        }
                        i10 += i11;
                    }
                }
                pair = null;
            }
        }
        if (pair == null) {
            return null;
        }
        return new Pair<>(pair.f21784a, Integer.valueOf(((String) pair.f21785b).length()));
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends Integer> invoke(CharSequence charSequence, Integer num) {
        return b(charSequence, num.intValue());
    }
}
