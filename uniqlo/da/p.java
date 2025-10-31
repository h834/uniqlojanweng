package da;

import android.util.SparseArray;

/* compiled from: ComplianceData.java */
/* loaded from: classes.dex */
public abstract class p {

    /* compiled from: ComplianceData.java */
    /* loaded from: classes.dex */
    public enum a {
        NOT_SET(0),
        EVENT_OVERRIDE(5);

        private static final SparseArray<a> valueMap;
        private final int value;

        static {
            a aVar = NOT_SET;
            a aVar2 = EVENT_OVERRIDE;
            SparseArray<a> sparseArray = new SparseArray<>();
            valueMap = sparseArray;
            sparseArray.put(0, aVar);
            sparseArray.put(5, aVar2);
        }

        a(int i10) {
            this.value = i10;
        }

        public static a forNumber(int i10) {
            return valueMap.get(i10);
        }

        public int getValue() {
            return this.value;
        }
    }

    public abstract s a();

    public abstract a b();
}
