package js;

import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReadWrite.kt */
/* loaded from: classes2.dex */
public final class h implements Sequence<String> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final BufferedReader f20554a;

    /* compiled from: ReadWrite.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Iterator<String>, ns.a {

        /* renamed from: a, reason: collision with root package name */
        public String f20555a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f20556b;

        public a() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f20555a == null && !this.f20556b) {
                String readLine = h.this.f20554a.readLine();
                this.f20555a = readLine;
                if (readLine == null) {
                    this.f20556b = true;
                }
            }
            if (this.f20555a != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public final String next() {
            if (hasNext()) {
                String str = this.f20555a;
                this.f20555a = null;
                Intrinsics.c(str);
                return str;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public h(@NotNull BufferedReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.f20554a = reader;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public final Iterator<String> iterator() {
        return new a();
    }
}
