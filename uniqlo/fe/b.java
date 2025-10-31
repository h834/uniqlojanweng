package fe;

import android.R;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.Log;
import e6.d0;
import e6.m;
import ek.l;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import wq.p;
import yq.j;
import zr.b0;

/* compiled from: DataCollectionDefaultChange.java */
/* loaded from: classes2.dex */
public final class b implements yq.b, d0, dagger.android.a, j, p6.a, ve.a {

    /* renamed from: a, reason: collision with root package name */
    public static final b f13767a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final b f13768b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final b f13769c = new b();

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f13770d = {R.attr.orientation, R.attr.clipToPadding, R.attr.descendantFocusability, com.uniqlo.sg.catalogue.R.attr.fastScrollEnabled, com.uniqlo.sg.catalogue.R.attr.fastScrollHorizontalThumbDrawable, com.uniqlo.sg.catalogue.R.attr.fastScrollHorizontalTrackDrawable, com.uniqlo.sg.catalogue.R.attr.fastScrollVerticalThumbDrawable, com.uniqlo.sg.catalogue.R.attr.fastScrollVerticalTrackDrawable, com.uniqlo.sg.catalogue.R.attr.layoutManager, com.uniqlo.sg.catalogue.R.attr.reverseLayout, com.uniqlo.sg.catalogue.R.attr.spanCount, com.uniqlo.sg.catalogue.R.attr.stackFromEnd};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f13771e = {com.uniqlo.sg.catalogue.R.attr.alignContent, com.uniqlo.sg.catalogue.R.attr.alignItems, com.uniqlo.sg.catalogue.R.attr.dividerDrawable, com.uniqlo.sg.catalogue.R.attr.dividerDrawableHorizontal, com.uniqlo.sg.catalogue.R.attr.dividerDrawableVertical, com.uniqlo.sg.catalogue.R.attr.flexDirection, com.uniqlo.sg.catalogue.R.attr.flexWrap, com.uniqlo.sg.catalogue.R.attr.justifyContent, com.uniqlo.sg.catalogue.R.attr.maxLine, com.uniqlo.sg.catalogue.R.attr.showDivider, com.uniqlo.sg.catalogue.R.attr.showDividerHorizontal, com.uniqlo.sg.catalogue.R.attr.showDividerVertical};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f13772f = {com.uniqlo.sg.catalogue.R.attr.layout_alignSelf, com.uniqlo.sg.catalogue.R.attr.layout_flexBasisPercent, com.uniqlo.sg.catalogue.R.attr.layout_flexGrow, com.uniqlo.sg.catalogue.R.attr.layout_flexShrink, com.uniqlo.sg.catalogue.R.attr.layout_maxHeight, com.uniqlo.sg.catalogue.R.attr.layout_maxWidth, com.uniqlo.sg.catalogue.R.attr.layout_minHeight, com.uniqlo.sg.catalogue.R.attr.layout_minWidth, com.uniqlo.sg.catalogue.R.attr.layout_order, com.uniqlo.sg.catalogue.R.attr.layout_wrapBefore};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f13773i = {com.uniqlo.sg.catalogue.R.attr.alignmentMode, com.uniqlo.sg.catalogue.R.attr.columnCount, com.uniqlo.sg.catalogue.R.attr.columnOrderPreserved, com.uniqlo.sg.catalogue.R.attr.orientation, com.uniqlo.sg.catalogue.R.attr.rowCount, com.uniqlo.sg.catalogue.R.attr.rowOrderPreserved, com.uniqlo.sg.catalogue.R.attr.useDefaultMargins};

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f13774p = {R.attr.layout_width, R.attr.layout_height, R.attr.layout_margin, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, com.uniqlo.sg.catalogue.R.attr.layout_column, com.uniqlo.sg.catalogue.R.attr.layout_columnSpan, com.uniqlo.sg.catalogue.R.attr.layout_columnWeight, com.uniqlo.sg.catalogue.R.attr.layout_gravity, com.uniqlo.sg.catalogue.R.attr.layout_row, com.uniqlo.sg.catalogue.R.attr.layout_rowSpan, com.uniqlo.sg.catalogue.R.attr.layout_rowWeight};

    public static long d(AtomicLong atomicLong, long j10) {
        long j11;
        do {
            j11 = atomicLong.get();
            if (j11 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j11, g(j11, j10)));
        return j11;
    }

    public static long g(long j10, long j11) {
        long j12 = j10 + j11;
        if (j12 < 0) {
            return Long.MAX_VALUE;
        }
        return j12;
    }

    public static void h(SpannableStringBuilder spannableStringBuilder, Object obj, int i10, int i11) {
        for (Object obj2 : spannableStringBuilder.getSpans(i10, i11, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i10 && spannableStringBuilder.getSpanEnd(obj2) == i11 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i10, i11, 33);
    }

    public static ArrayList i(byte[] bArr) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(((((bArr[11] & 255) << 8) | (bArr[10] & 255)) * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static int j(int i10, int i11, int i12) {
        if (i10 < i11) {
            return i11;
        }
        if (i10 > i12) {
            return i12;
        }
        return i10;
    }

    public static boolean k(String str, String str2) {
        char c10;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length != str2.length()) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (str.charAt(i10) != str2.charAt(i10) && ((c10 = (char) ((r4 | ' ') - 97)) >= 26 || c10 != ((char) ((r5 | ' ') - 97)))) {
                return false;
            }
        }
        return true;
    }

    public static long l(byte b9, byte b10) {
        int i10;
        int i11;
        int i12 = b9 & 255;
        int i13 = i12 & 3;
        if (i13 != 0) {
            i10 = 2;
            if (i13 != 1 && i13 != 2) {
                i10 = b10 & 63;
            }
        } else {
            i10 = 1;
        }
        int i14 = i12 >> 3;
        int i15 = i14 & 3;
        if (i14 >= 16) {
            i11 = 2500 << i15;
        } else if (i14 >= 12) {
            i11 = 10000 << (i15 & 1);
        } else if (i15 == 3) {
            i11 = 60000;
        } else {
            i11 = 10000 << i15;
        }
        return i10 * i11;
    }

    public static final int m(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (i10 < i11) {
                int i13 = i11 % i12;
                if (i13 < 0) {
                    i13 += i12;
                }
                int i14 = i10 % i12;
                if (i14 < 0) {
                    i14 += i12;
                }
                int i15 = (i13 - i14) % i12;
                if (i15 < 0) {
                    i15 += i12;
                }
                return i11 - i15;
            }
            return i11;
        }
        if (i12 < 0) {
            if (i10 > i11) {
                int i16 = -i12;
                int i17 = i10 % i16;
                if (i17 < 0) {
                    i17 += i16;
                }
                int i18 = i11 % i16;
                if (i18 < 0) {
                    i18 += i16;
                }
                int i19 = (i17 - i18) % i16;
                if (i19 < 0) {
                    i19 += i16;
                }
                return i11 + i19;
            }
            return i11;
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    public static void n(AtomicLong atomicLong, long j10) {
        long j11;
        long j12;
        do {
            j11 = atomicLong.get();
            if (j11 == Long.MAX_VALUE) {
                return;
            }
            j12 = j11 - j10;
            if (j12 < 0) {
                uq.a.b(new IllegalStateException(a0.f.g("More produced than requested: ", j12)));
                j12 = 0;
            }
        } while (!atomicLong.compareAndSet(j11, j12));
    }

    public static void o(Throwable th2) {
        if (!(th2 instanceof VirtualMachineError)) {
            if (!(th2 instanceof ThreadDeath)) {
                if (!(th2 instanceof LinkageError)) {
                    return;
                } else {
                    throw ((LinkageError) th2);
                }
            }
            throw ((ThreadDeath) th2);
        }
        throw ((VirtualMachineError) th2);
    }

    public static String p(String str) {
        boolean z10;
        boolean z11;
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt >= 'A' && charAt <= 'Z') {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (c10 >= 'A' && c10 <= 'Z') {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        charArray[i10] = (char) (c10 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    public static String q(String str) {
        boolean z10;
        boolean z11;
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            char charAt = str.charAt(i10);
            if (charAt >= 'a' && charAt <= 'z') {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (c10 >= 'a' && c10 <= 'z') {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        charArray[i10] = (char) (c10 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    public static int r(int i10) {
        int[] iArr = {1, 2, 3};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 != 0) {
                if (i13 == i10) {
                    return i12;
                }
            } else {
                throw null;
            }
        }
        return 1;
    }

    public static int s(int i10) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i11 = 0; i11 < 6; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 != 0) {
                if (i13 == i10) {
                    return i12;
                }
            } else {
                throw null;
            }
        }
        return 1;
    }

    @Override // yq.j
    public Object apply(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return p.f(it);
    }

    @Override // p6.a
    public File b(k6.e eVar) {
        return null;
    }

    @Override // ve.a
    public void c(Bundle bundle) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
    }

    @Override // e6.d0
    public Object e(f6.c cVar, float f10) {
        return m.b(cVar, f10);
    }

    @Override // dagger.android.a
    public /* bridge */ /* synthetic */ void f(Object obj) {
    }

    @Override // yq.b
    public Object apply(Object obj, Object obj2) {
        l navigationBusinessModel = (l) obj;
        int intValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(navigationBusinessModel, "navigationBusinessModel");
        ek.m mVar = (ek.m) navigationBusinessModel;
        if (mVar.f13130a.get(Integer.valueOf(intValue)) == null) {
            new ek.p(b0.f39229a);
        }
        return new Pair(mVar, Integer.valueOf(intValue));
    }

    @Override // p6.a
    public void a(k6.e eVar, n6.g gVar) {
    }
}
