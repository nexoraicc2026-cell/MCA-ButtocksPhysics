package com.mcabutt.client.gui;

/**
 * Helper that inserts the "buttock_extra" page into MCA's Villager Editor page list.
 *
 * Strategy (mirrors mcabp's BreastEditorPage):
 *  - Prefer placing the page immediately after "breast_extra" (so it sits next to breasts).
 *  - If breast_extra is not present, place it after "body".
 *  - Fallback: append at the end.
 */
public final class ButtockEditorPage {

    public static final String NAME = "buttock_extra";

    private static final String AFTER_BREAST = "breast_extra";
    private static final String AFTER_BODY = "body";

    private ButtockEditorPage() {}

    /**
     * @param pages existing page id array from VillagerEditorScreen#getPages()
     * @return new array with "buttock_extra" inserted in the preferred position
     */
    public static String[] insert(String[] pages) {
        if (pages == null || pages.length == 0) {
            return new String[]{NAME};
        }

        // already present?
        for (String p : pages) {
            if (NAME.equals(p)) {
                return pages;
            }
        }

        int insertAfter = -1;

        // 1) Prefer right after breast_extra
        for (int i = 0; i < pages.length; i++) {
            if (AFTER_BREAST.equals(pages[i])) {
                insertAfter = i;
                break;
            }
        }

        // 2) Else after body
        if (insertAfter < 0) {
            for (int i = 0; i < pages.length; i++) {
                if (AFTER_BODY.equals(pages[i])) {
                    insertAfter = i;
                    break;
                }
            }
        }

        // 3) Fallback – before last page
        if (insertAfter < 0) {
            insertAfter = Math.max(0, pages.length - 2);
        }

        String[] result = new String[pages.length + 1];
        System.arraycopy(pages, 0, result, 0, insertAfter + 1);
        result[insertAfter + 1] = NAME;
        if (insertAfter + 1 < pages.length) {
            System.arraycopy(pages, insertAfter + 1, result, insertAfter + 2, pages.length - insertAfter - 1);
        }
        return result;
    }

    public static boolean isPresent(String[] pages) {
        if (pages == null) return false;
        for (String p : pages) {
            if (NAME.equals(p)) return true;
        }
        return false;
    }
}
