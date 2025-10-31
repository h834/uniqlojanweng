package zr;

import com.google.android.gms.common.api.a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractList.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class c<E> extends zr.a<E> implements List<E> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f39230a = new a(null);

    /* compiled from: AbstractList.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class a {
        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static void a(int i10, int i11) {
            if (i10 >= 0 && i10 < i11) {
            } else {
                throw new IndexOutOfBoundsException(a0.a.j("index: ", i10, ", size: ", i11));
            }
        }

        public static void b(int i10, int i11) {
            if (i10 >= 0 && i10 <= i11) {
            } else {
                throw new IndexOutOfBoundsException(a0.a.j("index: ", i10, ", size: ", i11));
            }
        }

        public static void c(int i10, int i11, int i12) {
            if (i10 >= 0 && i11 <= i12) {
                if (i10 <= i11) {
                } else {
                    throw new IllegalArgumentException(a0.a.j("fromIndex: ", i10, " > toIndex: ", i11));
                }
            } else {
                StringBuilder j10 = androidx.activity.b.j("fromIndex: ", i10, ", toIndex: ", i11, ", size: ");
                j10.append(i12);
                throw new IndexOutOfBoundsException(j10.toString());
            }
        }

        public static int d(int i10, int i11) {
            int i12 = i10 + (i10 >> 1);
            if (i12 - i11 < 0) {
                i12 = i11;
            }
            if (i12 - 2147483639 > 0) {
                if (i11 <= 2147483639) {
                    return 2147483639;
                }
                return a.e.API_PRIORITY_OTHER;
            }
            return i12;
        }
    }

    /* compiled from: AbstractList.kt */
    /* loaded from: classes2.dex */
    public class b implements Iterator<E>, ns.a {

        /* renamed from: a, reason: collision with root package name */
        public int f39231a;

        public b() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f39231a < c.this.size()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final E next() {
            if (hasNext()) {
                int i10 = this.f39231a;
                this.f39231a = i10 + 1;
                return c.this.get(i10);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: AbstractList.kt */
    /* renamed from: zr.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0554c extends c<E>.b implements ListIterator<E> {
        public C0554c(int i10) {
            super();
            a aVar = c.f39230a;
            int size = c.this.size();
            aVar.getClass();
            a.b(i10, size);
            this.f39231a = i10;
        }

        @Override // java.util.ListIterator
        public final void add(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            if (this.f39231a > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f39231a;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            if (hasPrevious()) {
                int i10 = this.f39231a - 1;
                this.f39231a = i10;
                return c.this.get(i10);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f39231a - 1;
        }

        @Override // java.util.ListIterator
        public final void set(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: AbstractList.kt */
    /* loaded from: classes2.dex */
    public static final class d<E> extends c<E> implements RandomAccess {

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final c<E> f39234b;

        /* renamed from: c, reason: collision with root package name */
        public final int f39235c;

        /* renamed from: d, reason: collision with root package name */
        public final int f39236d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(@NotNull c<? extends E> list, int i10, int i11) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.f39234b = list;
            this.f39235c = i10;
            a aVar = c.f39230a;
            int size = list.size();
            aVar.getClass();
            a.c(i10, i11, size);
            this.f39236d = i11 - i10;
        }

        @Override // zr.a
        public final int a() {
            return this.f39236d;
        }

        @Override // zr.c, java.util.List
        public final E get(int i10) {
            c.f39230a.getClass();
            a.a(i10, this.f39236d);
            return this.f39234b.get(this.f39235c + i10);
        }
    }

    @Override // java.util.List
    public final void add(int i10, E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        Collection other = (Collection) obj;
        f39230a.getClass();
        Intrinsics.checkNotNullParameter(this, "c");
        Intrinsics.checkNotNullParameter(other, "other");
        if (size() == other.size()) {
            Iterator<E> it = other.iterator();
            Iterator<E> it2 = iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.a(it2.next(), it.next())) {
                }
            }
            return true;
        }
        return false;
    }

    public abstract E get(int i10);

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int i10;
        f39230a.getClass();
        Intrinsics.checkNotNullParameter(this, "c");
        int i11 = 1;
        for (E e10 : this) {
            int i12 = i11 * 31;
            if (e10 != null) {
                i10 = e10.hashCode();
            } else {
                i10 = 0;
            }
            i11 = i12 + i10;
        }
        return i11;
    }

    public int indexOf(E e10) {
        Iterator<E> it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (!Intrinsics.a(it.next(), e10)) {
                i10++;
            } else {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    @NotNull
    public Iterator<E> iterator() {
        return new b();
    }

    public int lastIndexOf(E e10) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (Intrinsics.a(listIterator.previous(), e10)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    @NotNull
    public final ListIterator<E> listIterator() {
        return new C0554c(0);
    }

    @Override // java.util.List
    public final E remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final E set(int i10, E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @NotNull
    public final List<E> subList(int i10, int i11) {
        return new d(this, i10, i11);
    }

    @Override // java.util.List
    @NotNull
    public final ListIterator<E> listIterator(int i10) {
        return new C0554c(i10);
    }
}
