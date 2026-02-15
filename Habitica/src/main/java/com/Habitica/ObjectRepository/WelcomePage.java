package com.Habitica.ObjectRepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {
	WebDriver driver;
	
	public WelcomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//div[text()=' Add Task '] ")
	private WebElement AddTaskButton;
	
	@FindBy(xpath="//input[@placeholder='Search']")
	private WebElement SearchTextField;
	
	public WebElement getSearchTextField() {
		return SearchTextField;
	}
	@FindBy(xpath="//div[@class='sortable-tasks']/descendant::h3[@class='task-title markdown']")
	private List<WebElement> HabitsOptios;
	
	public List<WebElement> getHabitsOptios() {
		return HabitsOptios;
	}
	@FindBy(xpath="//div[@class='task-label ml-2'and contains(text(),'Habit')]")
	private WebElement HabitOption;
	
	@FindBy(xpath="//div[@class='task-label ml-2'and contains(text(),'Daily')]")
	private WebElement DailyOption;
	
	@FindBy(xpath="//div[@class='tasks-column col-lg-3 col-md-6 habit']")
	private WebElement HabitBlock;
	
	public WebElement getHabitBlock() {
		return HabitBlock;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getHabitOption() {
		return HabitOption;
	}

	public WebElement getDailyOption() {
		return DailyOption;
	}

	public WebElement getToDoOption() {
		return ToDoOption;
	}

	public WebElement getRewardOption() {
		return RewardOption;
	}
	@FindBy(xpath="//div[@class='task-label ml-2'and contains(text(),'To Do')]")
	private WebElement ToDoOption;
	
	@FindBy(xpath="//div[@class='task-label ml-2'and contains(text(),'Reward')]")
	private WebElement RewardOption;
	
	@FindBy(xpath="//h2[text()=' Dailies ']/following-sibling::div/div[text()=' All ']")
	private WebElement DailiesLink;
	
	
	
	public WebElement getDailiesLink() {
		return DailiesLink;
	}
	@FindBy(xpath="//div[@class='task-control daily-todo-control task-neutral-control-inner-daily-todo']")
	private WebElement ToDoSelectCheckBox;
	
	@FindBy(xpath="//div[@class='d-flex justify-content-between']/descendant::h3")
	private WebElement ToDotaskCompleted;
	
	@FindBy(xpath="//div[text()=' Active ']")
	private WebElement ActiveLink;
	
	
	public WebElement getToDotaskCompleted() {
		return ToDotaskCompleted;
	}

	public WebElement getActiveLink() {
		return ActiveLink;
	}

	public WebElement getToDoSelectCheckBox() {
		return ToDoSelectCheckBox;
	}
	@FindBy(xpath="//textarea[@class='quick-add'and@placeholder='Add a Habit']")
	private WebElement AddAHabitTextField;
	
	@FindBy(xpath="//textarea[@class='quick-add'and@placeholder='Add a Daily']")
	private WebElement AddaDailtTextField;
	
	public WebElement getAddaToDoTextField() {
		return AddaToDoTextField;
	}
	@FindBy(xpath="//textarea[@placeholder='Add a To Do']")
	private WebElement AddaToDoTextField ;
	
	@FindBy(xpath="//textarea[@class='quick-add'and@placeholder='Add a Reward']")
	private WebElement AddaReward;
	
	@FindBy(xpath="//div[@class='filter small-text'and contains(text(),'All')]")
	private WebElement AllLink;
	
	@FindBy(xpath="//div[@class='filter small-text'and contains(text(),'Strong')]")
	private WebElement StrongLink;
	
	@FindBy(xpath="//div[@class='filter small-text'and contains(text(),'Not Due')]")
	private WebElement NotDueLink;
	
	@FindBy(xpath="//div[@class='filter small-text'and contains(text(),'Scheduled')]")
	private WebElement ScheduledLink;
	
	@FindBy(xpath="//div[@class='filter small-text'and contains(text(),'Complete')]")
	private WebElement CompleteLink;
	
	@FindBy(xpath="//div[@class='filter small-text'and contains(text(),'Custom')]")
	private WebElement CustomLink;
	
	@FindBy(xpath="//div[@class='filter small-text'and contains(text(),'Wishlist')]")
	private WebElement WishlistLink;
	
	@FindBy(xpath="(//textarea[@placeholder='Add a Habit']/../descendant::div[@class='svg-icon positive'])[1]")
	private WebElement ScoreUpButton;
	
	@FindBy(xpath="(//textarea[@placeholder='Add a Habit']/../descendant::div[@class='svg-icon negative'])[1]")
	private WebElement ScoredownButton;
	
	@FindBy(xpath="(//textarea[@placeholder='Add a Daily']/../descendant::div[@class='task-control daily-todo-control task-good-control-inner-daily-todo'])[1]")
	private WebElement DailiesCheckBox;
	
	@FindBy(xpath="(//textarea[@placeholder='Add a Daily']/../descendant::div[@aria-pressed='false'])[1]")
	private WebElement DailiesOptionKebab;
	
	@FindBy(xpath="(//textarea[@placeholder='Add a To Do']/../descendant::div[@aria-pressed='false'])[1]")
	private WebElement ToDoOptionKebab;
	
	@FindBy(xpath="(//textarea[@placeholder='Add a Habit']/../descendant::div[@aria-pressed='false'])[1]")
	private WebElement HabitsOptionKebab;
	
	@FindBy(xpath="(//div[@class='d-flex']/descendant::span[@class='text'])[1]")
	private WebElement HabitKebabOptionEdit;
	
	@FindBy(xpath="(//div[@class='d-flex']/descendant::span[@class='text'])[2]")
	private WebElement HabitKebabOptionToTop;
	
	@FindBy(xpath="(//div[@class='d-flex']/descendant::span[@class='text'])[3]")
	private WebElement HabitKebabOptionToBottom;
	
	@FindBy(xpath="(//div[@class='d-flex']/descendant::span[@class='text'])[4]")
	private WebElement HabitKebabOptionDelete;
	
	@FindBy(xpath="//strong[text()='Shirt']")
	private WebElement Shirt;
	
	public WebElement getShirt() {
		return Shirt;
	}
	@FindBy(xpath="(//div[@class='task-content']/descendant::span[@class='text'])[1]")
	private WebElement DailiesKebabOptionEdit;
	
	@FindBy(xpath="//div[@class='modal-content']/descendant::div[@class='svg-icon svg-close color']")
	private WebElement CancelButton;
	
	public WebElement getCancelButton() {
		return CancelButton;
	}
	@FindBy(xpath="(//div[@class='habitica-menu-dropdown-toggle']/following-sibling::div[@class='dropdown-menu dropdown-menu-right']/descendant::a[text()='Customize Avatar'])[2]")
	private WebElement CustomizeAvatarLink;
	
	@FindBy(xpath="(//div[@class='task-content']/descendant::span[@class='text'])[2]")
	private WebElement DailiesKebabOptionToTop;
	
	public WebElement getCustomizeAvatarLink() {
		return CustomizeAvatarLink;
	}
	@FindBy(xpath="//a[text()=' Shops ']")
	private  WebElement ShopsLink;
	
	public WebElement getShopsLink() {
		return ShopsLink;
	}
	@FindBy(xpath="(//div[@class='task-content']/descendant::span[@class='text'])[3]")
	private WebElement DailiesKebabOptionToBottom;
	
	public WebElement getYellowShirt() {
		return YellowShirt;
	}
	@FindBy(xpath="//div[@id='broad_shirt_yellow']")
	private WebElement YellowShirt;
	
	@FindBy(xpath="//div[@id='broad_shirt_blue']")
	private WebElement BlueShirt;
	
	public WebElement getBlueShirt() {
		return BlueShirt;
	}
	@FindBy(xpath="(//div[@class='task-content']/descendant::span[@class='text'])[4]")
	private WebElement DailiesKebabOptionDelete;
	
	@FindBy(xpath="//textarea[@placeholder='Add a To Do']/following-sibling::div/descendant::span[1]")
	private WebElement ToDoKebabOptionEdit ;
	
	@FindBy(xpath="//a[text()=' Party ']")
	private WebElement PartyLink;
	
	@FindBy(xpath="//a[text()=' Group ']")
	private WebElement GroupLink;
	
	public WebElement getPartyLink() {
		return PartyLink;
	}

	public WebElement getGroupLink() {
		return GroupLink;
	}

	public WebElement getHelpLink() {
		return HelpLink;
	}

	public WebElement getChallangesLink() {
		return ChallangesLink;
	}
	@FindBy(xpath="//a[text()=' Help ']")
	private WebElement HelpLink;
	
	@FindBy(xpath="//a[text()=' Challenges ']")
	private WebElement ChallangesLink;
	
	@FindBy(xpath="//button[@class='btn btn-secondary dropdown-toggle ml-2 d-flex align-items-center search-button']")
	private WebElement TasksLink;
	
	public WebElement getTasksLink() {
		return TasksLink;
	}
	@FindBy(xpath="//textarea[@placeholder='Add a To Do']/following-sibling::div/descendant::span[2]")
	private WebElement ToDoKebabOptionToTop;
	
	@FindBy(xpath="//textarea[@placeholder='Add a To Do']/following-sibling::div/descendant::span[3]")
	private WebElement ToDoKebabOptionToBottom ;
	
	@FindBy(xpath="//div[@class='member-stats']/descendant::span[1]")
	private WebElement DisplayName ;
	
	@FindBy(xpath="//a[text()=' Inventory ']")
	private WebElement InventoryLink;
	
	@FindBy(xpath="//div[@class='member-stats']/descendant::span[5]")
	private WebElement Health ;
	
	@FindBy(xpath="//div[@class='member-stats']/descendant::span[6]")
	private WebElement Experience ;
	
	@FindBy(xpath="//div[@class='member-stats']/descendant::span[7]")
	private WebElement Mana ;
	
	
	public WebElement getInventoryLink() {
		return InventoryLink;
	}
	@FindBy(xpath="//div[@class='item-with-icon gem']/span")
	private WebElement Gems ;
	
	@FindBy(xpath="//div[@class='form-inline desktop-only']/descendant::div[@class='top-menu-icon svg-icon']")
	private WebElement Notification ;
	
	public WebElement getNotification() {
		return Notification;
	}
	@FindBy(xpath="//div[@class='item-with-icon gold']/span")
	private WebElement Gold ;
	
	@FindBy(xpath="(//button[text()=' Learn More '])[2]")
	private WebElement LearnMoreButton ;
	
	public WebElement getLearnMoreButton() {
		return LearnMoreButton;
	}
	@FindBy(xpath="(//div[@class='top-menu-icon svg-icon mr-2'])[3]")
	private WebElement UserIcon ;
	
	@FindBy(xpath="//button[@class='btn btn-secondary dropdown-toggle ml-2 d-flex align-items-center search-button']")
	private WebElement TagsDropdown;
	
	public WebElement getTagsDropdown() {
		return TagsDropdown;
	}
	@FindBy(xpath="(//a[.='Log Out'])[2]")
	private WebElement LogoutLink ;
	
	@FindBy(xpath="(//a[.='Profile'])[2]")
	private WebElement profileLink ;
	
	public WebElement getAddTaskButton() {
		return AddTaskButton;
	}

	public WebElement getAddAHabitTextField() {
		return AddAHabitTextField;
	}

	public WebElement getAddaDailtTextField() {
		return AddaDailtTextField;
	}

	

	public WebElement getAddaReward() {
		return AddaReward;
	}

	public WebElement getAllLink() {
		return AllLink;
	}

	public WebElement getStrongLink() {
		return StrongLink;
	}

	public WebElement getNotDueLink() {
		return NotDueLink;
	}

	public WebElement getScheduledLink() {
		return ScheduledLink;
	}

	public WebElement getCompleteLink() {
		return CompleteLink;
	}

	public WebElement getCustomLink() {
		return CustomLink;
	}

	public WebElement getWishlistLink() {
		return WishlistLink;
	}

	public WebElement getScoreUpButton() {
		return ScoreUpButton;
	}

	public WebElement getScoredownButton() {
		return ScoredownButton;
	}

	public WebElement getDailiesCheckBox() {
		return DailiesCheckBox;
	}

	public WebElement getDailiesOptionKebab() {
		return DailiesOptionKebab;
	}

	public WebElement getToDoOptionKebab() {
		return ToDoOptionKebab;
	}

	public WebElement getHabitsOptionKebab() {
		return HabitsOptionKebab;
	}

	public WebElement getHabitKebabOptionEdit() {
		return HabitKebabOptionEdit;
	}

	public WebElement getHabitKebabOptionToTop() {
		return HabitKebabOptionToTop;
	}

	public WebElement getHabitKebabOptionToBottom() {
		return HabitKebabOptionToBottom;
	}

	public WebElement getHabitKebabOptionDelete() {
		return HabitKebabOptionDelete;
	}

	public WebElement getDailiesKebabOptionEdit() {
		return DailiesKebabOptionEdit;
	}

	public WebElement getDailiesKebabOptionToTop() {
		return DailiesKebabOptionToTop;
	}

	public WebElement getDailiesKebabOptionToBottom() {
		return DailiesKebabOptionToBottom;
	}

	public WebElement getDailiesKebabOptionDelete() {
		return DailiesKebabOptionDelete;
	}

	public WebElement getToDoKebabOptionEdit() {
		return ToDoKebabOptionEdit;
	}

	public WebElement getToDoKebabOptionToTop() {
		return ToDoKebabOptionToTop;
	}

	public WebElement getToDoKebabOptionToBottom() {
		return ToDoKebabOptionToBottom;
	}

	public WebElement getDisplayName() {
		return DisplayName;
	}

	public WebElement getHealth() {
		return Health;
	}

	public WebElement getExperience() {
		return Experience;
	}

	public WebElement getMana() {
		return Mana;
	}

	public WebElement getGems() {
		return Gems;
	}

	public WebElement getGold() {
		return Gold;
	}

	public WebElement getUserIcon() {
		return UserIcon;
	}

	public WebElement getLogoutLink() {
		return LogoutLink;
	}

	public WebElement getProfileLink() {
		return profileLink;
	}

	public WebElement getSettingLink() {
		return SettingLink;
	}
	@FindBy(xpath="(//a[.=' Settings '])[2]")
	private WebElement SettingLink ;

		}
	


