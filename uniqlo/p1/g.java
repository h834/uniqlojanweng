package p1;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.d;
import java.lang.ref.WeakReference;

/* compiled from: EmojiTextWatcher.java */
/* loaded from: classes.dex */
public final class g implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    public final EditText f26970a;

    /* renamed from: c, reason: collision with root package name */
    public a f26972c;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f26971b = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f26973d = true;

    /* compiled from: EmojiTextWatcher.java */
    /* loaded from: classes.dex */
    public static class a extends d.e {

        /* renamed from: a, reason: collision with root package name */
        public final WeakReference f26974a;

        public a(EditText editText) {
            this.f26974a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.d.e
        public final void b() {
            g.a((EditText) this.f26974a.get(), 1);
        }
    }

    public g(EditText editText) {
        this.f26970a = editText;
    }

    public static void a(EditText editText, int i10) {
        int length;
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.d a10 = androidx.emoji2.text.d.a();
            if (editableText == null) {
                length = 0;
            } else {
                a10.getClass();
                length = editableText.length();
            }
            a10.f(0, length, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r1 == false) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        boolean z10;
        int b9;
        boolean z11;
        EditText editText = this.f26970a;
        if (!editText.isInEditMode()) {
            if (this.f26973d) {
                z10 = false;
                if (!this.f26971b) {
                    if (androidx.emoji2.text.d.f3251j != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                if (!z10 && i11 <= i12 && (charSequence instanceof Spannable)) {
                    b9 = androidx.emoji2.text.d.a().b();
                    if (b9 != 0) {
                        if (b9 != 1) {
                            if (b9 != 3) {
                                return;
                            }
                        } else {
                            androidx.emoji2.text.d.a().f(i10, i12 + i10, (Spannable) charSequence);
                            return;
                        }
                    }
                    androidx.emoji2.text.d a10 = androidx.emoji2.text.d.a();
                    if (this.f26972c == null) {
                        this.f26972c = new a(editText);
                    }
                    a10.g(this.f26972c);
                }
                return;
            }
            z10 = true;
            if (!z10) {
                b9 = androidx.emoji2.text.d.a().b();
                if (b9 != 0) {
                }
                androidx.emoji2.text.d a102 = androidx.emoji2.text.d.a();
                if (this.f26972c == null) {
                }
                a102.g(this.f26972c);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
