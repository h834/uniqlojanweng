package com.google.android.flexbox;

import ag.x;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import qa.c;
import v0.g;

/* compiled from: FlexboxHelper.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final qa.a f8385a;

    /* renamed from: b, reason: collision with root package name */
    public boolean[] f8386b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f8387c;

    /* renamed from: d, reason: collision with root package name */
    public long[] f8388d;

    /* renamed from: e, reason: collision with root package name */
    public long[] f8389e;

    /* compiled from: FlexboxHelper.java */
    /* renamed from: com.google.android.flexbox.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0104a {

        /* renamed from: a, reason: collision with root package name */
        public List<c> f8390a;

        /* renamed from: b, reason: collision with root package name */
        public int f8391b;
    }

    /* compiled from: FlexboxHelper.java */
    /* loaded from: classes.dex */
    public static class b implements Comparable<b> {

        /* renamed from: a, reason: collision with root package name */
        public int f8392a;

        /* renamed from: b, reason: collision with root package name */
        public int f8393b;

        @Override // java.lang.Comparable
        public final int compareTo(@NonNull b bVar) {
            b bVar2 = bVar;
            int i10 = this.f8393b;
            int i11 = bVar2.f8393b;
            if (i10 != i11) {
                return i10 - i11;
            }
            return this.f8392a - bVar2.f8392a;
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Order{order=");
            sb2.append(this.f8393b);
            sb2.append(", index=");
            return androidx.activity.b.g(sb2, this.f8392a, '}');
        }
    }

    public a(qa.a aVar) {
        this.f8385a = aVar;
    }

    public static ArrayList e(int i10, int i11, List list) {
        int i12 = (i10 - i11) / 2;
        ArrayList arrayList = new ArrayList();
        c cVar = new c();
        cVar.f28313g = i12;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            if (i13 == 0) {
                arrayList.add(cVar);
            }
            arrayList.add((c) list.get(i13));
            if (i13 == list.size() - 1) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    public static int[] r(int i10, ArrayList arrayList, SparseIntArray sparseIntArray) {
        Collections.sort(arrayList);
        sparseIntArray.clear();
        int[] iArr = new int[i10];
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            int i12 = bVar.f8392a;
            iArr[i11] = i12;
            sparseIntArray.append(i12, bVar.f8393b);
            i11++;
        }
        return iArr;
    }

    public final void a(List<c> list, c cVar, int i10, int i11) {
        cVar.f28318m = i11;
        this.f8385a.i(cVar);
        cVar.f28321p = i10;
        list.add(cVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x020a, code lost:
    
        if (r8 < (r13 + r15)) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(C0104a c0104a, int i10, int i11, int i12, int i13, int i14, List<c> list) {
        List<c> list2;
        boolean z10;
        int paddingTop;
        int paddingBottom;
        int paddingStart;
        int paddingEnd;
        int i15;
        C0104a c0104a2;
        boolean z11;
        List<c> list3;
        int i16;
        int l10;
        int g4;
        int measuredHeight;
        int E;
        int y10;
        int i17;
        int i18;
        int i19;
        boolean z12;
        List<c> list4;
        boolean z13;
        int i20;
        int i21;
        boolean z14;
        boolean z15;
        int[] iArr;
        int measuredHeight2;
        int E2;
        int y11;
        int measuredWidth;
        int z16;
        int P;
        boolean z17;
        int i22;
        int i23;
        boolean z18;
        int i24;
        int minimumWidth;
        int minimumHeight;
        int i25;
        boolean z19;
        boolean z20;
        int i26 = i10;
        qa.a aVar = this.f8385a;
        boolean j10 = aVar.j();
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (list == null) {
            list2 = new ArrayList<>();
        } else {
            list2 = list;
        }
        c0104a.f8390a = list2;
        if (i14 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10) {
            paddingTop = aVar.getPaddingStart();
        } else {
            paddingTop = aVar.getPaddingTop();
        }
        if (j10) {
            paddingBottom = aVar.getPaddingEnd();
        } else {
            paddingBottom = aVar.getPaddingBottom();
        }
        if (j10) {
            paddingStart = aVar.getPaddingTop();
        } else {
            paddingStart = aVar.getPaddingStart();
        }
        if (j10) {
            paddingEnd = aVar.getPaddingBottom();
        } else {
            paddingEnd = aVar.getPaddingEnd();
        }
        c cVar = new c();
        int i27 = i13;
        cVar.f28320o = i27;
        int i28 = paddingTop + paddingBottom;
        cVar.f28311e = i28;
        int flexItemCount = aVar.getFlexItemCount();
        int i29 = Integer.MIN_VALUE;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        while (true) {
            if (i27 < flexItemCount) {
                View c10 = aVar.c(i27);
                if (c10 == null) {
                    if (i27 == flexItemCount - 1) {
                        z11 = z10;
                        if (cVar.h - cVar.f28314i != 0) {
                            z20 = true;
                            if (z20) {
                                a(list2, cVar, i27, i30);
                            }
                        }
                    } else {
                        z11 = z10;
                    }
                    z20 = false;
                    if (z20) {
                    }
                } else {
                    z11 = z10;
                    if (c10.getVisibility() == 8) {
                        int i33 = cVar.f28314i + 1;
                        cVar.f28314i = i33;
                        int i34 = cVar.h + 1;
                        cVar.h = i34;
                        if (i27 == flexItemCount - 1 && i34 - i33 != 0) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        if (z19) {
                            a(list2, cVar, i27, i30);
                        }
                    } else {
                        if (c10 instanceof CompoundButton) {
                            CompoundButton compoundButton = (CompoundButton) c10;
                            qa.b bVar = (qa.b) compoundButton.getLayoutParams();
                            i16 = flexItemCount;
                            int t7 = bVar.t();
                            list3 = list2;
                            int R = bVar.R();
                            Drawable a10 = z0.c.a(compoundButton);
                            if (a10 == null) {
                                minimumWidth = 0;
                            } else {
                                minimumWidth = a10.getMinimumWidth();
                            }
                            if (a10 == null) {
                                i25 = -1;
                                minimumHeight = 0;
                            } else {
                                minimumHeight = a10.getMinimumHeight();
                                i25 = -1;
                            }
                            if (t7 == i25) {
                                t7 = minimumWidth;
                            }
                            bVar.x(t7);
                            if (R == i25) {
                                R = minimumHeight;
                            }
                            bVar.F(R);
                        } else {
                            list3 = list2;
                            i16 = flexItemCount;
                        }
                        qa.b bVar2 = (qa.b) c10.getLayoutParams();
                        if (bVar2.p() == 4) {
                            cVar.f28319n.add(Integer.valueOf(i27));
                        }
                        if (j10) {
                            l10 = bVar2.v();
                        } else {
                            l10 = bVar2.l();
                        }
                        if (bVar2.L() != -1.0f && mode == 1073741824) {
                            l10 = Math.round(bVar2.L() * size);
                        }
                        if (j10) {
                            g4 = aVar.d(i26, bVar2.P() + bVar2.z() + i28, l10);
                            int g10 = aVar.g(i11, bVar2.y() + bVar2.E() + paddingStart + paddingEnd + i30, bVar2.l());
                            c10.measure(g4, g10);
                            v(c10, i27, g4, g10);
                        } else {
                            int d5 = aVar.d(i11, bVar2.P() + bVar2.z() + paddingStart + paddingEnd + i30, bVar2.v());
                            g4 = aVar.g(i26, bVar2.y() + bVar2.E() + i28, l10);
                            c10.measure(d5, g4);
                            v(c10, i27, d5, g4);
                        }
                        aVar.h(c10, i27);
                        c(c10, i27);
                        i31 = View.combineMeasuredStates(i31, c10.getMeasuredState());
                        int i35 = cVar.f28311e;
                        if (j10) {
                            measuredHeight = c10.getMeasuredWidth();
                        } else {
                            measuredHeight = c10.getMeasuredHeight();
                        }
                        if (j10) {
                            E = bVar2.z();
                        } else {
                            E = bVar2.E();
                        }
                        int i36 = E + measuredHeight;
                        if (j10) {
                            y10 = bVar2.P();
                        } else {
                            y10 = bVar2.y();
                        }
                        int i37 = y10 + i36;
                        int size2 = list3.size();
                        if (aVar.getFlexWrap() != 0) {
                            if (bVar2.S()) {
                                i17 = mode;
                                i18 = i28;
                                i19 = i32;
                            } else if (mode != 0) {
                                int maxLine = aVar.getMaxLine();
                                i17 = mode;
                                i18 = i28;
                                if (maxLine == -1 || maxLine > size2 + 1) {
                                    i19 = i32;
                                    int f10 = aVar.f(c10, i27, i19);
                                    if (f10 > 0) {
                                        i37 += f10;
                                    }
                                }
                                i19 = i32;
                                z12 = false;
                                if (z12) {
                                    if (cVar.h - cVar.f28314i > 0) {
                                        if (i27 > 0) {
                                            i24 = i27 - 1;
                                            list4 = list3;
                                        } else {
                                            list4 = list3;
                                            i24 = 0;
                                        }
                                        a(list4, cVar, i24, i30);
                                        i30 += cVar.f28313g;
                                    } else {
                                        list4 = list3;
                                    }
                                    if (j10) {
                                        if (bVar2.l() == -1) {
                                            c10.measure(g4, aVar.g(i11, bVar2.y() + bVar2.E() + aVar.getPaddingBottom() + aVar.getPaddingTop() + i30, bVar2.l()));
                                            c(c10, i27);
                                        }
                                    } else if (bVar2.v() == -1) {
                                        c10.measure(aVar.d(i11, bVar2.P() + bVar2.z() + aVar.getPaddingRight() + aVar.getPaddingLeft() + i30, bVar2.v()), g4);
                                        c(c10, i27);
                                    }
                                    cVar = new c();
                                    z13 = true;
                                    cVar.h = 1;
                                    i28 = i18;
                                    cVar.f28311e = i28;
                                    cVar.f28320o = i27;
                                    i21 = Integer.MIN_VALUE;
                                    i20 = 0;
                                } else {
                                    list4 = list3;
                                    i28 = i18;
                                    z13 = true;
                                    cVar.h++;
                                    i20 = i19 + 1;
                                    i21 = i29;
                                }
                                boolean z21 = cVar.f28322q;
                                if (bVar2.G() != 0.0f) {
                                    z14 = z13;
                                } else {
                                    z14 = false;
                                }
                                cVar.f28322q = z21 | z14;
                                boolean z22 = cVar.f28323r;
                                if (bVar2.q() != 0.0f) {
                                    z15 = z13;
                                } else {
                                    z15 = false;
                                }
                                cVar.f28323r = z22 | z15;
                                iArr = this.f8387c;
                                if (iArr != null) {
                                    iArr[i27] = list4.size();
                                }
                                int i38 = cVar.f28311e;
                                if (j10) {
                                    measuredHeight2 = c10.getMeasuredWidth();
                                } else {
                                    measuredHeight2 = c10.getMeasuredHeight();
                                }
                                if (j10) {
                                    E2 = bVar2.z();
                                } else {
                                    E2 = bVar2.E();
                                }
                                int i39 = E2 + measuredHeight2;
                                if (j10) {
                                    y11 = bVar2.P();
                                } else {
                                    y11 = bVar2.y();
                                }
                                cVar.f28311e = y11 + i39 + i38;
                                cVar.f28315j = bVar2.G() + cVar.f28315j;
                                cVar.f28316k = bVar2.q() + cVar.f28316k;
                                aVar.a(c10, i27, i20, cVar);
                                if (j10) {
                                    measuredWidth = c10.getMeasuredHeight();
                                } else {
                                    measuredWidth = c10.getMeasuredWidth();
                                }
                                if (j10) {
                                    z16 = bVar2.E();
                                } else {
                                    z16 = bVar2.z();
                                }
                                int i40 = z16 + measuredWidth;
                                if (j10) {
                                    P = bVar2.y();
                                } else {
                                    P = bVar2.P();
                                }
                                int max = Math.max(i21, aVar.k(c10) + P + i40);
                                cVar.f28313g = Math.max(cVar.f28313g, max);
                                if (j10) {
                                    if (aVar.getFlexWrap() != 2) {
                                        cVar.f28317l = Math.max(cVar.f28317l, bVar2.E() + c10.getBaseline());
                                    } else {
                                        cVar.f28317l = Math.max(cVar.f28317l, bVar2.y() + (c10.getMeasuredHeight() - c10.getBaseline()));
                                    }
                                }
                                if (i27 != i16 - 1 && cVar.h - cVar.f28314i != 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (z17) {
                                    a(list4, cVar, i27, i30);
                                    i30 += cVar.f28313g;
                                }
                                i22 = i14;
                                if (i22 == -1 && list4.size() > 0 && list4.get(list4.size() - 1).f28321p >= i22 && i27 >= i22 && !z11) {
                                    i23 = i12;
                                    i30 = -cVar.f28313g;
                                    z18 = true;
                                } else {
                                    i23 = i12;
                                    z18 = z11;
                                }
                                if (i30 <= i23 && z18) {
                                    c0104a2 = c0104a;
                                    i15 = i31;
                                    break;
                                }
                                i32 = i20;
                                i29 = max;
                                z10 = z18;
                                i27++;
                                i26 = i10;
                                list2 = list4;
                                flexItemCount = i16;
                                mode = i17;
                            }
                            z12 = true;
                            if (z12) {
                            }
                            boolean z212 = cVar.f28322q;
                            if (bVar2.G() != 0.0f) {
                            }
                            cVar.f28322q = z212 | z14;
                            boolean z222 = cVar.f28323r;
                            if (bVar2.q() != 0.0f) {
                            }
                            cVar.f28323r = z222 | z15;
                            iArr = this.f8387c;
                            if (iArr != null) {
                            }
                            int i382 = cVar.f28311e;
                            if (j10) {
                            }
                            if (j10) {
                            }
                            int i392 = E2 + measuredHeight2;
                            if (j10) {
                            }
                            cVar.f28311e = y11 + i392 + i382;
                            cVar.f28315j = bVar2.G() + cVar.f28315j;
                            cVar.f28316k = bVar2.q() + cVar.f28316k;
                            aVar.a(c10, i27, i20, cVar);
                            if (j10) {
                            }
                            if (j10) {
                            }
                            int i402 = z16 + measuredWidth;
                            if (j10) {
                            }
                            int max2 = Math.max(i21, aVar.k(c10) + P + i402);
                            cVar.f28313g = Math.max(cVar.f28313g, max2);
                            if (j10) {
                            }
                            if (i27 != i16 - 1) {
                            }
                            z17 = false;
                            if (z17) {
                            }
                            i22 = i14;
                            if (i22 == -1) {
                            }
                            i23 = i12;
                            z18 = z11;
                            if (i30 <= i23) {
                            }
                            i32 = i20;
                            i29 = max2;
                            z10 = z18;
                            i27++;
                            i26 = i10;
                            list2 = list4;
                            flexItemCount = i16;
                            mode = i17;
                        }
                        i17 = mode;
                        i18 = i28;
                        i19 = i32;
                        z12 = false;
                        if (z12) {
                        }
                        boolean z2122 = cVar.f28322q;
                        if (bVar2.G() != 0.0f) {
                        }
                        cVar.f28322q = z2122 | z14;
                        boolean z2222 = cVar.f28323r;
                        if (bVar2.q() != 0.0f) {
                        }
                        cVar.f28323r = z2222 | z15;
                        iArr = this.f8387c;
                        if (iArr != null) {
                        }
                        int i3822 = cVar.f28311e;
                        if (j10) {
                        }
                        if (j10) {
                        }
                        int i3922 = E2 + measuredHeight2;
                        if (j10) {
                        }
                        cVar.f28311e = y11 + i3922 + i3822;
                        cVar.f28315j = bVar2.G() + cVar.f28315j;
                        cVar.f28316k = bVar2.q() + cVar.f28316k;
                        aVar.a(c10, i27, i20, cVar);
                        if (j10) {
                        }
                        if (j10) {
                        }
                        int i4022 = z16 + measuredWidth;
                        if (j10) {
                        }
                        int max22 = Math.max(i21, aVar.k(c10) + P + i4022);
                        cVar.f28313g = Math.max(cVar.f28313g, max22);
                        if (j10) {
                        }
                        if (i27 != i16 - 1) {
                        }
                        z17 = false;
                        if (z17) {
                        }
                        i22 = i14;
                        if (i22 == -1) {
                        }
                        i23 = i12;
                        z18 = z11;
                        if (i30 <= i23) {
                        }
                        i32 = i20;
                        i29 = max22;
                        z10 = z18;
                        i27++;
                        i26 = i10;
                        list2 = list4;
                        flexItemCount = i16;
                        mode = i17;
                    }
                }
                z10 = z11;
                i22 = i14;
                i17 = mode;
                list4 = list2;
                i16 = flexItemCount;
                i27++;
                i26 = i10;
                list2 = list4;
                flexItemCount = i16;
                mode = i17;
            } else {
                i15 = i31;
                c0104a2 = c0104a;
                break;
            }
        }
        c0104a2.f8391b = i15;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(View view, int i10) {
        boolean z10;
        qa.b bVar = (qa.b) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z11 = true;
        if (measuredWidth < bVar.t()) {
            measuredWidth = bVar.t();
        } else if (measuredWidth > bVar.W()) {
            measuredWidth = bVar.W();
        } else {
            z10 = false;
            if (measuredHeight >= bVar.R()) {
                measuredHeight = bVar.R();
            } else if (measuredHeight > bVar.U()) {
                measuredHeight = bVar.U();
            } else {
                z11 = z10;
            }
            if (!z11) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
                view.measure(makeMeasureSpec, makeMeasureSpec2);
                v(view, i10, makeMeasureSpec, makeMeasureSpec2);
                this.f8385a.h(view, i10);
                return;
            }
            return;
        }
        z10 = true;
        if (measuredHeight >= bVar.R()) {
        }
        if (!z11) {
        }
    }

    public final void d(int i10, List list) {
        int i11 = this.f8387c[i10];
        if (i11 == -1) {
            i11 = 0;
        }
        if (list.size() > i11) {
            list.subList(i11, list.size()).clear();
        }
        int[] iArr = this.f8387c;
        int length = iArr.length - 1;
        if (i10 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i10, length, -1);
        }
        long[] jArr = this.f8388d;
        int length2 = jArr.length - 1;
        if (i10 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i10, length2, 0L);
        }
    }

    @NonNull
    public final ArrayList f(int i10) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            qa.b bVar = (qa.b) this.f8385a.e(i11).getLayoutParams();
            b bVar2 = new b();
            bVar2.f8393b = bVar.getOrder();
            bVar2.f8392a = i11;
            arrayList.add(bVar2);
        }
        return arrayList;
    }

    public final void g(int i10, int i11, int i12) {
        int mode;
        int size;
        qa.a aVar = this.f8385a;
        int flexDirection = aVar.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException(x.f("Invalid flex direction: ", flexDirection));
            }
            mode = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
        } else {
            mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
        }
        List<c> flexLinesInternal = aVar.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = aVar.getSumOfCrossSize() + i12;
            int i13 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f28313g = size - i12;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = aVar.getAlignContent();
                if (alignContent != 1) {
                    if (alignContent != 2) {
                        if (alignContent != 3) {
                            if (alignContent != 4) {
                                if (alignContent == 5 && sumOfCrossSize < size) {
                                    float size2 = (size - sumOfCrossSize) / flexLinesInternal.size();
                                    int size3 = flexLinesInternal.size();
                                    float f10 = 0.0f;
                                    while (i13 < size3) {
                                        c cVar = flexLinesInternal.get(i13);
                                        float f11 = cVar.f28313g + size2;
                                        if (i13 == flexLinesInternal.size() - 1) {
                                            f11 += f10;
                                            f10 = 0.0f;
                                        }
                                        int round = Math.round(f11);
                                        float f12 = (f11 - round) + f10;
                                        if (f12 > 1.0f) {
                                            round++;
                                            f12 -= 1.0f;
                                        } else if (f12 < -1.0f) {
                                            round--;
                                            f12 += 1.0f;
                                        }
                                        f10 = f12;
                                        cVar.f28313g = round;
                                        i13++;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (sumOfCrossSize >= size) {
                                aVar.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
                                return;
                            }
                            int size4 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                            ArrayList arrayList = new ArrayList();
                            c cVar2 = new c();
                            cVar2.f28313g = size4;
                            for (c cVar3 : flexLinesInternal) {
                                arrayList.add(cVar2);
                                arrayList.add(cVar3);
                                arrayList.add(cVar2);
                            }
                            aVar.setFlexLines(arrayList);
                            return;
                        }
                        if (sumOfCrossSize < size) {
                            float size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                            ArrayList arrayList2 = new ArrayList();
                            int size6 = flexLinesInternal.size();
                            float f13 = 0.0f;
                            while (i13 < size6) {
                                arrayList2.add(flexLinesInternal.get(i13));
                                if (i13 != flexLinesInternal.size() - 1) {
                                    c cVar4 = new c();
                                    if (i13 == flexLinesInternal.size() - 2) {
                                        cVar4.f28313g = Math.round(f13 + size5);
                                        f13 = 0.0f;
                                    } else {
                                        cVar4.f28313g = Math.round(size5);
                                    }
                                    int i14 = cVar4.f28313g;
                                    float f14 = (size5 - i14) + f13;
                                    if (f14 > 1.0f) {
                                        cVar4.f28313g = i14 + 1;
                                        f14 -= 1.0f;
                                    } else if (f14 < -1.0f) {
                                        cVar4.f28313g = i14 - 1;
                                        f14 += 1.0f;
                                    }
                                    f13 = f14;
                                    arrayList2.add(cVar4);
                                }
                                i13++;
                            }
                            aVar.setFlexLines(arrayList2);
                            return;
                        }
                        return;
                    }
                    aVar.setFlexLines(e(size, sumOfCrossSize, flexLinesInternal));
                    return;
                }
                c cVar5 = new c();
                cVar5.f28313g = size - sumOfCrossSize;
                flexLinesInternal.add(0, cVar5);
            }
        }
    }

    public final void h(int i10, int i11, int i12) {
        int size;
        int paddingLeft;
        int paddingRight;
        qa.a aVar = this.f8385a;
        int flexItemCount = aVar.getFlexItemCount();
        boolean[] zArr = this.f8386b;
        int i13 = 0;
        if (zArr == null) {
            this.f8386b = new boolean[Math.max(flexItemCount, 10)];
        } else if (zArr.length < flexItemCount) {
            this.f8386b = new boolean[Math.max(zArr.length * 2, flexItemCount)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i12 >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        int flexDirection2 = aVar.getFlexDirection();
        if (flexDirection2 != 0 && flexDirection2 != 1) {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException(x.f("Invalid flex direction: ", flexDirection));
            }
            int mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode != 1073741824) {
                size = aVar.getLargestMainSize();
            }
            paddingLeft = aVar.getPaddingTop();
            paddingRight = aVar.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i10);
            size = View.MeasureSpec.getSize(i10);
            int largestMainSize = aVar.getLargestMainSize();
            if (mode2 != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = aVar.getPaddingLeft();
            paddingRight = aVar.getPaddingRight();
        }
        int i14 = paddingRight + paddingLeft;
        int[] iArr = this.f8387c;
        if (iArr != null) {
            i13 = iArr[i12];
        }
        List<c> flexLinesInternal = aVar.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i13 < size2) {
            c cVar = flexLinesInternal.get(i13);
            int i15 = cVar.f28311e;
            if (i15 < size && cVar.f28322q) {
                l(i10, i11, cVar, size, i14, false);
            } else if (i15 > size && cVar.f28323r) {
                q(i10, i11, cVar, size, i14, false);
            }
            i13++;
        }
    }

    public final void i(int i10) {
        int[] iArr = this.f8387c;
        if (iArr == null) {
            this.f8387c = new int[Math.max(i10, 10)];
        } else if (iArr.length < i10) {
            this.f8387c = Arrays.copyOf(this.f8387c, Math.max(iArr.length * 2, i10));
        }
    }

    public final void j(int i10) {
        long[] jArr = this.f8388d;
        if (jArr == null) {
            this.f8388d = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.f8388d = Arrays.copyOf(this.f8388d, Math.max(jArr.length * 2, i10));
        }
    }

    public final void k(int i10) {
        long[] jArr = this.f8389e;
        if (jArr == null) {
            this.f8389e = new long[Math.max(i10, 10)];
        } else if (jArr.length < i10) {
            this.f8389e = Arrays.copyOf(this.f8389e, Math.max(jArr.length * 2, i10));
        }
    }

    public final void l(int i10, int i11, c cVar, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int i16;
        double d5;
        double d10;
        float f10 = cVar.f28315j;
        if (f10 > 0.0f && i12 >= (i14 = cVar.f28311e)) {
            float f11 = (i12 - i14) / f10;
            cVar.f28311e = i13 + cVar.f28312f;
            if (!z10) {
                cVar.f28313g = Integer.MIN_VALUE;
            }
            int i17 = 0;
            boolean z11 = false;
            int i18 = 0;
            float f12 = 0.0f;
            while (i17 < cVar.h) {
                int i19 = cVar.f28320o + i17;
                qa.a aVar = this.f8385a;
                View c10 = aVar.c(i19);
                if (c10 != null && c10.getVisibility() != 8) {
                    qa.b bVar = (qa.b) c10.getLayoutParams();
                    int flexDirection = aVar.getFlexDirection();
                    if (flexDirection != 0 && flexDirection != 1) {
                        int measuredHeight = c10.getMeasuredHeight();
                        long[] jArr = this.f8389e;
                        if (jArr != null) {
                            measuredHeight = (int) (jArr[i19] >> 32);
                        }
                        int measuredWidth = c10.getMeasuredWidth();
                        long[] jArr2 = this.f8389e;
                        i15 = i14;
                        if (jArr2 != null) {
                            measuredWidth = (int) jArr2[i19];
                        }
                        if (!this.f8386b[i19] && bVar.G() > 0.0f) {
                            float G = (bVar.G() * f11) + measuredHeight;
                            if (i17 == cVar.h - 1) {
                                G += f12;
                                f12 = 0.0f;
                            }
                            int round = Math.round(G);
                            if (round > bVar.U()) {
                                round = bVar.U();
                                this.f8386b[i19] = true;
                                cVar.f28315j -= bVar.G();
                                z11 = true;
                            } else {
                                float f13 = (G - round) + f12;
                                double d11 = f13;
                                if (d11 > 1.0d) {
                                    round++;
                                    d10 = d11 - 1.0d;
                                } else {
                                    if (d11 < -1.0d) {
                                        round--;
                                        d10 = d11 + 1.0d;
                                    }
                                    f12 = f13;
                                }
                                f13 = (float) d10;
                                f12 = f13;
                            }
                            int n10 = n(i10, bVar, cVar.f28318m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(round, 1073741824);
                            c10.measure(n10, makeMeasureSpec);
                            measuredWidth = c10.getMeasuredWidth();
                            int measuredHeight2 = c10.getMeasuredHeight();
                            v(c10, i19, n10, makeMeasureSpec);
                            aVar.h(c10, i19);
                            measuredHeight = measuredHeight2;
                        }
                        i16 = Math.max(i18, aVar.k(c10) + bVar.P() + bVar.z() + measuredWidth);
                        cVar.f28311e = bVar.y() + bVar.E() + measuredHeight + cVar.f28311e;
                    } else {
                        i15 = i14;
                        int measuredWidth2 = c10.getMeasuredWidth();
                        long[] jArr3 = this.f8389e;
                        if (jArr3 != null) {
                            measuredWidth2 = (int) jArr3[i19];
                        }
                        int measuredHeight3 = c10.getMeasuredHeight();
                        long[] jArr4 = this.f8389e;
                        if (jArr4 != null) {
                            measuredHeight3 = (int) (jArr4[i19] >> 32);
                        }
                        if (!this.f8386b[i19] && bVar.G() > 0.0f) {
                            float G2 = (bVar.G() * f11) + measuredWidth2;
                            if (i17 == cVar.h - 1) {
                                G2 += f12;
                                f12 = 0.0f;
                            }
                            int round2 = Math.round(G2);
                            if (round2 > bVar.W()) {
                                round2 = bVar.W();
                                this.f8386b[i19] = true;
                                cVar.f28315j -= bVar.G();
                                z11 = true;
                            } else {
                                float f14 = (G2 - round2) + f12;
                                double d12 = f14;
                                if (d12 > 1.0d) {
                                    round2++;
                                    d5 = d12 - 1.0d;
                                } else {
                                    if (d12 < -1.0d) {
                                        round2--;
                                        d5 = d12 + 1.0d;
                                    }
                                    f12 = f14;
                                }
                                f14 = (float) d5;
                                f12 = f14;
                            }
                            int m4 = m(i11, bVar, cVar.f28318m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(round2, 1073741824);
                            c10.measure(makeMeasureSpec2, m4);
                            int measuredWidth3 = c10.getMeasuredWidth();
                            int measuredHeight4 = c10.getMeasuredHeight();
                            v(c10, i19, makeMeasureSpec2, m4);
                            aVar.h(c10, i19);
                            measuredWidth2 = measuredWidth3;
                            measuredHeight3 = measuredHeight4;
                        }
                        int max = Math.max(i18, aVar.k(c10) + bVar.y() + bVar.E() + measuredHeight3);
                        cVar.f28311e = bVar.P() + bVar.z() + measuredWidth2 + cVar.f28311e;
                        i16 = max;
                    }
                    cVar.f28313g = Math.max(cVar.f28313g, i16);
                    i18 = i16;
                } else {
                    i15 = i14;
                }
                i17++;
                i14 = i15;
            }
            int i20 = i14;
            if (z11 && i20 != cVar.f28311e) {
                l(i10, i11, cVar, i12, i13, true);
            }
        }
    }

    public final int m(int i10, qa.b bVar, int i11) {
        qa.a aVar = this.f8385a;
        int g4 = aVar.g(i10, bVar.y() + bVar.E() + aVar.getPaddingBottom() + aVar.getPaddingTop() + i11, bVar.l());
        int size = View.MeasureSpec.getSize(g4);
        if (size > bVar.U()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.U(), View.MeasureSpec.getMode(g4));
        }
        if (size < bVar.R()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.R(), View.MeasureSpec.getMode(g4));
        }
        return g4;
    }

    public final int n(int i10, qa.b bVar, int i11) {
        qa.a aVar = this.f8385a;
        int d5 = aVar.d(i10, bVar.P() + bVar.z() + aVar.getPaddingRight() + aVar.getPaddingLeft() + i11, bVar.v());
        int size = View.MeasureSpec.getSize(d5);
        if (size > bVar.W()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.W(), View.MeasureSpec.getMode(d5));
        }
        if (size < bVar.t()) {
            return View.MeasureSpec.makeMeasureSpec(bVar.t(), View.MeasureSpec.getMode(d5));
        }
        return d5;
    }

    public final void o(View view, c cVar, int i10, int i11, int i12, int i13) {
        qa.b bVar = (qa.b) view.getLayoutParams();
        qa.a aVar = this.f8385a;
        int alignItems = aVar.getAlignItems();
        if (bVar.p() != -1) {
            alignItems = bVar.p();
        }
        int i14 = cVar.f28313g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3) {
                        if (alignItems != 4) {
                            return;
                        }
                    } else if (aVar.getFlexWrap() != 2) {
                        int max = Math.max(cVar.f28317l - view.getBaseline(), bVar.E());
                        view.layout(i10, i11 + max, i12, i13 + max);
                        return;
                    } else {
                        int max2 = Math.max(view.getBaseline() + (cVar.f28317l - view.getMeasuredHeight()), bVar.y());
                        view.layout(i10, i11 - max2, i12, i13 - max2);
                        return;
                    }
                } else {
                    int E = ((bVar.E() + (i14 - view.getMeasuredHeight())) - bVar.y()) / 2;
                    if (aVar.getFlexWrap() != 2) {
                        int i15 = i11 + E;
                        view.layout(i10, i15, i12, view.getMeasuredHeight() + i15);
                        return;
                    } else {
                        int i16 = i11 - E;
                        view.layout(i10, i16, i12, view.getMeasuredHeight() + i16);
                        return;
                    }
                }
            } else {
                if (aVar.getFlexWrap() != 2) {
                    int i17 = i11 + i14;
                    view.layout(i10, (i17 - view.getMeasuredHeight()) - bVar.y(), i12, i17 - bVar.y());
                    return;
                }
                view.layout(i10, bVar.E() + view.getMeasuredHeight() + (i11 - i14), i12, bVar.E() + view.getMeasuredHeight() + (i13 - i14));
                return;
            }
        }
        if (aVar.getFlexWrap() != 2) {
            view.layout(i10, bVar.E() + i11, i12, bVar.E() + i13);
        } else {
            view.layout(i10, i11 - bVar.y(), i12, i13 - bVar.y());
        }
    }

    public final void p(View view, c cVar, boolean z10, int i10, int i11, int i12, int i13) {
        qa.b bVar = (qa.b) view.getLayoutParams();
        int alignItems = this.f8385a.getAlignItems();
        if (bVar.p() != -1) {
            alignItems = bVar.p();
        }
        int i14 = cVar.f28313g;
        if (alignItems != 0) {
            if (alignItems != 1) {
                if (alignItems != 2) {
                    if (alignItems != 3 && alignItems != 4) {
                        return;
                    }
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int c10 = ((g.c(marginLayoutParams) + (i14 - view.getMeasuredWidth())) - g.b(marginLayoutParams)) / 2;
                    if (!z10) {
                        view.layout(i10 + c10, i11, i12 + c10, i13);
                        return;
                    } else {
                        view.layout(i10 - c10, i11, i12 - c10, i13);
                        return;
                    }
                }
            } else {
                if (!z10) {
                    view.layout(((i10 + i14) - view.getMeasuredWidth()) - bVar.P(), i11, ((i12 + i14) - view.getMeasuredWidth()) - bVar.P(), i13);
                    return;
                }
                view.layout(bVar.z() + view.getMeasuredWidth() + (i10 - i14), i11, bVar.z() + view.getMeasuredWidth() + (i12 - i14), i13);
                return;
            }
        }
        if (!z10) {
            view.layout(bVar.z() + i10, i11, bVar.z() + i12, i13);
        } else {
            view.layout(i10 - bVar.P(), i11, i12 - bVar.P(), i13);
        }
    }

    public final void q(int i10, int i11, c cVar, int i12, int i13, boolean z10) {
        float f10;
        View view;
        int max;
        int i14;
        qa.a aVar;
        View view2;
        int i15;
        int i16 = cVar.f28311e;
        float f11 = cVar.f28316k;
        if (f11 > 0.0f && i12 <= i16) {
            float f12 = (i16 - i12) / f11;
            cVar.f28311e = i13 + cVar.f28312f;
            if (!z10) {
                cVar.f28313g = Integer.MIN_VALUE;
            }
            int i17 = 0;
            boolean z11 = false;
            int i18 = 0;
            float f13 = 0.0f;
            while (i17 < cVar.h) {
                int i19 = cVar.f28320o + i17;
                qa.a aVar2 = this.f8385a;
                View c10 = aVar2.c(i19);
                if (c10 != null && c10.getVisibility() != 8) {
                    qa.b bVar = (qa.b) c10.getLayoutParams();
                    int flexDirection = aVar2.getFlexDirection();
                    if (flexDirection != 0 && flexDirection != 1) {
                        int measuredHeight = c10.getMeasuredHeight();
                        long[] jArr = this.f8389e;
                        if (jArr != null) {
                            measuredHeight = (int) (jArr[i19] >> 32);
                        }
                        int measuredWidth = c10.getMeasuredWidth();
                        long[] jArr2 = this.f8389e;
                        if (jArr2 != null) {
                            measuredWidth = (int) jArr2[i19];
                        }
                        if (!this.f8386b[i19] && bVar.q() > 0.0f) {
                            float q10 = measuredHeight - (bVar.q() * f12);
                            if (i17 == cVar.h - 1) {
                                q10 += f13;
                                f13 = 0.0f;
                            }
                            int round = Math.round(q10);
                            if (round < bVar.R()) {
                                i15 = bVar.R();
                                this.f8386b[i19] = true;
                                cVar.f28316k -= bVar.q();
                                z11 = true;
                            } else {
                                float f14 = (q10 - round) + f13;
                                double d5 = f14;
                                if (d5 > 1.0d) {
                                    round++;
                                    f14 -= 1.0f;
                                } else if (d5 < -1.0d) {
                                    round--;
                                    f14 += 1.0f;
                                }
                                f13 = f14;
                                i15 = round;
                            }
                            int n10 = n(i10, bVar, cVar.f28318m);
                            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                            c10.measure(n10, makeMeasureSpec);
                            measuredWidth = c10.getMeasuredWidth();
                            int measuredHeight2 = c10.getMeasuredHeight();
                            v(c10, i19, n10, makeMeasureSpec);
                            aVar = aVar2;
                            aVar.h(c10, i19);
                            view2 = c10;
                            measuredHeight = measuredHeight2;
                        } else {
                            aVar = aVar2;
                            view2 = c10;
                        }
                        max = Math.max(i18, aVar.k(view2) + bVar.P() + bVar.z() + measuredWidth);
                        cVar.f28311e = bVar.y() + bVar.E() + measuredHeight + cVar.f28311e;
                        f10 = f12;
                    } else {
                        int measuredWidth2 = c10.getMeasuredWidth();
                        long[] jArr3 = this.f8389e;
                        if (jArr3 != null) {
                            measuredWidth2 = (int) jArr3[i19];
                        }
                        int measuredHeight3 = c10.getMeasuredHeight();
                        long[] jArr4 = this.f8389e;
                        if (jArr4 != null) {
                            long j10 = jArr4[i19];
                            view = c10;
                            measuredHeight3 = (int) (j10 >> 32);
                        } else {
                            view = c10;
                        }
                        if (!this.f8386b[i19] && bVar.q() > 0.0f) {
                            float q11 = measuredWidth2 - (bVar.q() * f12);
                            boolean z12 = true;
                            if (i17 == cVar.h - 1) {
                                q11 += f13;
                                f13 = 0.0f;
                            }
                            int round2 = Math.round(q11);
                            if (round2 < bVar.t()) {
                                i14 = bVar.t();
                                this.f8386b[i19] = true;
                                cVar.f28316k -= bVar.q();
                                f10 = f12;
                            } else {
                                float f15 = (q11 - round2) + f13;
                                f10 = f12;
                                boolean z13 = z11;
                                double d10 = f15;
                                if (d10 > 1.0d) {
                                    round2++;
                                    f15 -= 1.0f;
                                } else if (d10 < -1.0d) {
                                    round2--;
                                    f15 += 1.0f;
                                }
                                f13 = f15;
                                i14 = round2;
                                z12 = z13;
                            }
                            int m4 = m(i11, bVar, cVar.f28318m);
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
                            view.measure(makeMeasureSpec2, m4);
                            measuredWidth2 = view.getMeasuredWidth();
                            int measuredHeight4 = view.getMeasuredHeight();
                            v(view, i19, makeMeasureSpec2, m4);
                            aVar2.h(view, i19);
                            z11 = z12;
                            measuredHeight3 = measuredHeight4;
                        } else {
                            f10 = f12;
                            z11 = z11;
                        }
                        max = Math.max(i18, aVar2.k(view) + bVar.y() + bVar.E() + measuredHeight3);
                        cVar.f28311e = bVar.P() + bVar.z() + measuredWidth2 + cVar.f28311e;
                    }
                    cVar.f28313g = Math.max(cVar.f28313g, max);
                    i18 = max;
                } else {
                    f10 = f12;
                    z11 = z11;
                }
                i17++;
                f12 = f10;
            }
            if (z11 && i16 != cVar.f28311e) {
                q(i10, i11, cVar, i12, i13, true);
            }
        }
    }

    public final void s(View view, int i10, int i11) {
        int measuredHeight;
        qa.b bVar = (qa.b) view.getLayoutParams();
        int z10 = (i10 - bVar.z()) - bVar.P();
        qa.a aVar = this.f8385a;
        int min = Math.min(Math.max(z10 - aVar.k(view), bVar.t()), bVar.W());
        long[] jArr = this.f8389e;
        if (jArr != null) {
            measuredHeight = (int) (jArr[i11] >> 32);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec2, makeMeasureSpec);
        v(view, i11, makeMeasureSpec2, makeMeasureSpec);
        aVar.h(view, i11);
    }

    public final void t(View view, int i10, int i11) {
        int measuredWidth;
        qa.b bVar = (qa.b) view.getLayoutParams();
        int E = (i10 - bVar.E()) - bVar.y();
        qa.a aVar = this.f8385a;
        int min = Math.min(Math.max(E - aVar.k(view), bVar.R()), bVar.U());
        long[] jArr = this.f8389e;
        if (jArr != null) {
            measuredWidth = (int) jArr[i11];
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        view.measure(makeMeasureSpec, makeMeasureSpec2);
        v(view, i11, makeMeasureSpec, makeMeasureSpec2);
        aVar.h(view, i11);
    }

    public final void u(int i10) {
        int i11;
        View c10;
        qa.a aVar = this.f8385a;
        if (i10 >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        if (aVar.getAlignItems() == 4) {
            int[] iArr = this.f8387c;
            if (iArr != null) {
                i11 = iArr[i10];
            } else {
                i11 = 0;
            }
            List<c> flexLinesInternal = aVar.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            while (i11 < size) {
                c cVar = flexLinesInternal.get(i11);
                int i12 = cVar.h;
                for (int i13 = 0; i13 < i12; i13++) {
                    int i14 = cVar.f28320o + i13;
                    if (i13 < aVar.getFlexItemCount() && (c10 = aVar.c(i14)) != null && c10.getVisibility() != 8) {
                        qa.b bVar = (qa.b) c10.getLayoutParams();
                        if (bVar.p() == -1 || bVar.p() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    throw new IllegalArgumentException(x.f("Invalid flex direction: ", flexDirection));
                                }
                                s(c10, cVar.f28313g, i14);
                            } else {
                                t(c10, cVar.f28313g, i14);
                            }
                        }
                    }
                }
                i11++;
            }
            return;
        }
        for (c cVar2 : aVar.getFlexLinesInternal()) {
            Iterator it = cVar2.f28319n.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                View c11 = aVar.c(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException(x.f("Invalid flex direction: ", flexDirection));
                    }
                    s(c11, cVar2.f28313g, num.intValue());
                } else {
                    t(c11, cVar2.f28313g, num.intValue());
                }
            }
        }
    }

    public final void v(View view, int i10, int i11, int i12) {
        long[] jArr = this.f8388d;
        if (jArr != null) {
            jArr[i10] = (i11 & 4294967295L) | (i12 << 32);
        }
        long[] jArr2 = this.f8389e;
        if (jArr2 != null) {
            jArr2[i10] = (view.getMeasuredWidth() & 4294967295L) | (view.getMeasuredHeight() << 32);
        }
    }
}
