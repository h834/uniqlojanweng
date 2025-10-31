package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import androidx.emoji2.text.d;
import androidx.emoji2.text.h;
import m0.c;

/* compiled from: EmojiProcessor.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final d.i f3269a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final h f3270b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final d.InterfaceC0031d f3271c;

    /* compiled from: EmojiProcessor.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public int f3272a = 1;

        /* renamed from: b, reason: collision with root package name */
        public final h.a f3273b;

        /* renamed from: c, reason: collision with root package name */
        public h.a f3274c;

        /* renamed from: d, reason: collision with root package name */
        public h.a f3275d;

        /* renamed from: e, reason: collision with root package name */
        public int f3276e;

        /* renamed from: f, reason: collision with root package name */
        public int f3277f;

        public a(h.a aVar) {
            this.f3273b = aVar;
            this.f3274c = aVar;
        }

        public final int a(int i10) {
            h.a aVar;
            boolean z10;
            SparseArray<h.a> sparseArray = this.f3274c.f3290a;
            if (sparseArray == null) {
                aVar = null;
            } else {
                aVar = sparseArray.get(i10);
            }
            int i11 = 1;
            if (this.f3272a != 2) {
                if (aVar == null) {
                    b();
                } else {
                    this.f3272a = 2;
                    this.f3274c = aVar;
                    this.f3277f = 1;
                    i11 = 2;
                }
            } else {
                if (aVar != null) {
                    this.f3274c = aVar;
                    this.f3277f++;
                } else {
                    boolean z11 = false;
                    if (i10 == 65038) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        b();
                    } else {
                        if (i10 == 65039) {
                            z11 = true;
                        }
                        if (!z11) {
                            h.a aVar2 = this.f3274c;
                            if (aVar2.f3291b != null) {
                                if (this.f3277f == 1) {
                                    if (c()) {
                                        this.f3275d = this.f3274c;
                                        b();
                                    } else {
                                        b();
                                    }
                                } else {
                                    this.f3275d = aVar2;
                                    b();
                                }
                                i11 = 3;
                            } else {
                                b();
                            }
                        }
                    }
                }
                i11 = 2;
            }
            this.f3276e = i10;
            return i11;
        }

        public final void b() {
            this.f3272a = 1;
            this.f3274c = this.f3273b;
            this.f3277f = 0;
        }

        public final boolean c() {
            boolean z10;
            boolean z11;
            o1.a c10 = this.f3274c.f3291b.c();
            int a10 = c10.a(6);
            if (a10 != 0 && c10.f25536b.get(a10 + c10.f25535a) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
            if (this.f3276e == 65039) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                return false;
            }
            return true;
        }
    }

    public f(@NonNull h hVar, @NonNull d.i iVar, @NonNull b bVar) {
        this.f3269a = iVar;
        this.f3270b = hVar;
        this.f3271c = bVar;
    }

    public static boolean a(@NonNull Editable editable, @NonNull KeyEvent keyEvent, boolean z10) {
        boolean z11;
        n1.f[] fVarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11 && (fVarArr = (n1.f[]) editable.getSpans(selectionStart, selectionEnd, n1.f.class)) != null && fVarArr.length > 0) {
            for (n1.f fVar : fVarArr) {
                int spanStart = editable.getSpanStart(fVar);
                int spanEnd = editable.getSpanEnd(fVar);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean b(CharSequence charSequence, int i10, int i11, n1.e eVar) {
        int i12;
        if (eVar.f23827c == 0) {
            d.InterfaceC0031d interfaceC0031d = this.f3271c;
            o1.a c10 = eVar.c();
            int a10 = c10.a(8);
            if (a10 != 0) {
                c10.f25536b.getShort(a10 + c10.f25535a);
            }
            b bVar = (b) interfaceC0031d;
            bVar.getClass();
            ThreadLocal<StringBuilder> threadLocal = b.f3247b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb2 = threadLocal.get();
            sb2.setLength(0);
            while (i10 < i11) {
                sb2.append(charSequence.charAt(i10));
                i10++;
            }
            TextPaint textPaint = bVar.f3248a;
            String sb3 = sb2.toString();
            int i13 = m0.c.f23018a;
            if (c.a.a(textPaint, sb3)) {
                i12 = 2;
            } else {
                i12 = 1;
            }
            eVar.f23827c = i12;
        }
        if (eVar.f23827c != 2) {
            return false;
        }
        return true;
    }
}
