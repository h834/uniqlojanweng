package p1;

import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.emoji2.text.d;

/* compiled from: EmojiInputConnection.java */
/* loaded from: classes.dex */
public final class c extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f26957a;

    /* renamed from: b, reason: collision with root package name */
    public final a f26958b;

    /* compiled from: EmojiInputConnection.java */
    /* loaded from: classes.dex */
    public static class a {
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0050, code lost:
        
            if (java.lang.Character.isHighSurrogate(r5) != false) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x008d, code lost:
        
            if (java.lang.Character.isLowSurrogate(r5) != false) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0080, code lost:
        
            if (r11 != false) goto L72;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static boolean a(@NonNull InputConnection inputConnection, @NonNull Editable editable, int i10, int i11, boolean z10) {
            boolean z11;
            int min;
            Object obj = androidx.emoji2.text.d.f3250i;
            if (editable == null || inputConnection == null || i10 < 0 || i11 < 0) {
                return false;
            }
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                return false;
            }
            if (z10) {
                int max = Math.max(i10, 0);
                int length = editable.length();
                if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                    loop0: while (true) {
                        boolean z12 = false;
                        while (true) {
                            if (max == 0) {
                                break loop0;
                            }
                            selectionStart--;
                            if (selectionStart < 0) {
                                if (!z12) {
                                    selectionStart = 0;
                                }
                            } else {
                                char charAt = editable.charAt(selectionStart);
                                if (z12) {
                                    break;
                                }
                                if (Character.isSurrogate(charAt)) {
                                    if (Character.isHighSurrogate(charAt)) {
                                        break loop0;
                                    }
                                    z12 = true;
                                } else {
                                    max--;
                                }
                            }
                        }
                        max--;
                    }
                }
                selectionStart = -1;
                int max2 = Math.max(i11, 0);
                min = editable.length();
                if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                    loop2: while (true) {
                        boolean z13 = false;
                        while (true) {
                            if (max2 == 0) {
                                min = selectionEnd;
                                break loop2;
                            }
                            if (selectionEnd < min) {
                                char charAt2 = editable.charAt(selectionEnd);
                                if (z13) {
                                    break;
                                }
                                if (!Character.isSurrogate(charAt2)) {
                                    max2--;
                                    selectionEnd++;
                                } else {
                                    if (Character.isLowSurrogate(charAt2)) {
                                        break loop2;
                                    }
                                    selectionEnd++;
                                    z13 = true;
                                }
                            }
                        }
                        max2--;
                        selectionEnd++;
                    }
                }
                min = -1;
                if (selectionStart == -1 || min == -1) {
                    return false;
                }
            } else {
                selectionStart = Math.max(selectionStart - i10, 0);
                min = Math.min(selectionEnd + i11, editable.length());
            }
            n1.f[] fVarArr = (n1.f[]) editable.getSpans(selectionStart, min, n1.f.class);
            if (fVarArr == null || fVarArr.length <= 0) {
                return false;
            }
            for (n1.f fVar : fVarArr) {
                int spanStart = editable.getSpanStart(fVar);
                int spanEnd = editable.getSpanEnd(fVar);
                selectionStart = Math.min(spanStart, selectionStart);
                min = Math.max(spanEnd, min);
            }
            int max3 = Math.max(selectionStart, 0);
            int min2 = Math.min(min, editable.length());
            inputConnection.beginBatchEdit();
            editable.delete(max3, min2);
            inputConnection.endBatchEdit();
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NonNull EditText editText, @NonNull InputConnection inputConnection, @NonNull EditorInfo editorInfo) {
        super(inputConnection, false);
        boolean z10;
        int i10;
        a aVar = new a();
        this.f26957a = editText;
        this.f26958b = aVar;
        if (androidx.emoji2.text.d.f3251j != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            androidx.emoji2.text.d a10 = androidx.emoji2.text.d.a();
            if ((a10.b() == 1) && editorInfo != null) {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                d.a aVar2 = a10.f3256e;
                aVar2.getClass();
                Bundle bundle = editorInfo.extras;
                o1.b bVar = aVar2.f3260c.f3286a;
                int a11 = bVar.a(4);
                if (a11 != 0) {
                    i10 = bVar.f25536b.getInt(a11 + bVar.f25535a);
                } else {
                    i10 = 0;
                }
                bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", i10);
                Bundle bundle2 = editorInfo.extras;
                aVar2.f3261a.getClass();
                bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i10, int i11) {
        Editable editableText = this.f26957a.getEditableText();
        this.f26958b.getClass();
        if (!a.a(this, editableText, i10, i11, false) && !super.deleteSurroundingText(i10, i11)) {
            return false;
        }
        return true;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        Editable editableText = this.f26957a.getEditableText();
        this.f26958b.getClass();
        if (a.a(this, editableText, i10, i11, true) || super.deleteSurroundingTextInCodePoints(i10, i11)) {
            return true;
        }
        return false;
    }
}
