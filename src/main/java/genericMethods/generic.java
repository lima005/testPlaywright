package genericMethods;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class generic {

	private Playwright playwright;
	private Browser browser;
	private Page page;

	public void launch(String url, boolean headless) {
		close();
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(headless));
		page = browser.newPage();
		if (url != null && !url.trim().isEmpty()) {
			page.navigate(url);
		}
	}

	public Page getPage() {
		return page;
	}

	public void close() {
		try {
			if (page != null) {
				page.close();
				page = null;
			}
			if (browser != null) {
				browser.close();
				browser = null;
			}
			if (playwright != null) {
				playwright.close();
				playwright = null;
			}
		} catch (Exception e) {
			// swallow exceptions during cleanup
		}
	}

	public void click(Page page, String selector) {
		if (page == null) {
			throw new IllegalArgumentException("page must not be null");
		}
		if (selector == null || selector.trim().isEmpty()) {
			throw new IllegalArgumentException("selector must not be null or empty");
		}
		Locator locator = page.locator(selector);
		waitForVisible(locator, 5000);
		locator.click();
	}

	public void fill(Page page, String selector, String text) {
		if (page == null) {
			throw new IllegalArgumentException("page must not be null");
		}
		if (selector == null || selector.trim().isEmpty()) {
			throw new IllegalArgumentException("selector must not be null or empty");
		}
		Locator locator = page.locator(selector);
		waitForVisible(locator, 5000);
		locator.fill(text == null ? "" : text);
		locator.press("Enter");
		
	}

	private void waitForVisible(Locator locator, int timeoutMs) {
		if (locator == null) return;
		final long end = System.currentTimeMillis() + timeoutMs;
		while (System.currentTimeMillis() < end) {
			try {
				if (locator.isVisible()) {
					return;
				}
			} catch (Exception e) {
				
			}
			try {
				Thread.sleep(200);
			} catch (InterruptedException ie) {
				Thread.currentThread().interrupt();
				return;
			}
		}
	}


	public String getText(Page page, String selector) {
		if (page == null || selector == null || selector.trim().isEmpty()) {
			return null;
		}
		Locator locator = page.locator(selector);
		String txt = locator.textContent();
		return txt == null ? null : txt.trim();
	}


	public boolean isVisible(Page page, String selector) {
		if (page == null || selector == null || selector.trim().isEmpty()) {
			return false;
		}
		Locator locator = page.locator(selector);
		final long end = System.currentTimeMillis() + 5000;
		while (System.currentTimeMillis() < end) {
			try {
				if (locator.count() > 0 && locator.isVisible()) {
					return true;
				}
			} catch (Exception e) {
				// ignore and retry until timeout
			}
			try {
				Thread.sleep(200);
			} catch (InterruptedException ie) {
				Thread.currentThread().interrupt();
				return false;
			}
		}
		return false;
	}
	
	public void scrollDown(Page page, String selector) {
		if (page == null || selector == null || selector.trim().isEmpty()) return;
		Locator locator = page.locator(selector);
		// wait until element exists in DOM (or timeout)
		final long end = System.currentTimeMillis() + 5000;
		boolean found = false;
		while (System.currentTimeMillis() < end) {
			try {
				if (locator.count() > 0) { found = true; break; }
			} catch (Exception e) {
				// ignore and retry
			}
			try { Thread.sleep(200); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); return; }
		}
		if (!found) return;

		try {
			locator.scrollIntoViewIfNeeded();
		} catch (Throwable t) {
			// fallback: evaluate an XPath-based scrollIntoView in the page context
//			try {
//				page.evaluate("selector => { var node = document.evaluate(selector, document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue; if(node) node.scrollIntoView({behavior:'auto', block:'center'}); }", selector);
//			} catch (Throwable t2) {
//				// last resort: try window scroll by a fixed amount
//				try {
//					page.evaluate("() => window.scrollBy(0, window.innerHeight)");
//				} catch (Throwable t3) {
//					// ignore
//				}
//			}
		}
		// small pause to allow layout to settle
		try { Thread.sleep(250); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
	}

}
