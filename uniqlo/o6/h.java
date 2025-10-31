package o6;

/* compiled from: IntegerArrayAdapter.java */
/* loaded from: classes.dex */
public final class h implements a<int[]> {
    @Override // o6.a
    public final String a() {
        return "IntegerArrayPool";
    }

    @Override // o6.a
    public final int b() {
        return 4;
    }

    @Override // o6.a
    public final int c(int[] iArr) {
        return iArr.length;
    }

    @Override // o6.a
    public final int[] newArray(int i10) {
        return new int[i10];
    }
}
